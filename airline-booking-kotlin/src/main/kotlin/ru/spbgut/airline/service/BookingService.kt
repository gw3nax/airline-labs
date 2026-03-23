package ru.spbgut.airline.service

import org.springframework.stereotype.Service
import ru.spbgut.airline.domain.Booking
import ru.spbgut.airline.repository.BookingRepository

@Service
class BookingService(
    private val flightService: FlightService,
    private val bookingRepository: BookingRepository,
    private val notificationGateway: NotificationGateway
) {
    fun createBooking(userId: Long, flightId: Long, seats: Int, fareType: String): Booking {
        require(seats > 0) { "Количество мест должно быть положительным" }
        require(fareType in listOf("ECONOMY", "BUSINESS")) { "Некорректный тариф" }

        val flight = flightService.findFlight(flightId) ?: error("Рейс не найден")
        require(flight.availableSeats >= seats) { "Недостаточно мест" }

        val multiplier = if (fareType == "BUSINESS") 3 else 1
        val totalPrice = flight.basePrice * seats * multiplier
        val booking = Booking(userId, flightId, seats, totalPrice, fareType)
        bookingRepository.save(booking)
        notificationGateway.sendBooking(userId, flightId, "Бронирование подтверждено")
        return booking
    }
}
