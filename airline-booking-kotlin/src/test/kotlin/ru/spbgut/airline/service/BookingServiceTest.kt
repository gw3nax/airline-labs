package ru.spbgut.airline.service

import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import ru.spbgut.airline.repository.InMemoryBookingRepository
import ru.spbgut.airline.repository.InMemoryFlightRepository

class BookingServiceTest {
    private val flightRepository = InMemoryFlightRepository()
    private val flightService = FlightService(flightRepository)
    private val bookingRepository = InMemoryBookingRepository()
    private val notificationGateway = mockk<NotificationGateway>(relaxed = true)
    private val service = BookingService(flightService, bookingRepository, notificationGateway)

    @Test
    fun `creates economy booking`() {
        val flight = flightService.createFlight("SU100", "LED", "SVO", 120, 8500)
        val booking = service.createBooking(1, flight.id, 1, "ECONOMY")
        assertEquals(8500, booking.totalPrice)
        verify { notificationGateway.sendBooking(1, flight.id, "Бронирование подтверждено") }
    }

    @Test
    fun `creates business booking`() {
        val flight = flightService.createFlight("SU100", "LED", "SVO", 120, 2000)
        val booking = service.createBooking(1, flight.id, 1, "BUSINESS")
        assertEquals(6000, booking.totalPrice)
        verify { notificationGateway.sendBooking(1, flight.id, "Бронирование подтверждено") }
    }

    @Test
    fun `rejects invalid fare`() {
        val flight = flightService.createFlight("SU200", "LED", "KZN", 60, 6400)
        assertThrows(IllegalArgumentException::class.java) {
            service.createBooking(1, flight.id, 1, "PREMIUM")
        }
    }
}
