package ru.spbgut.airline.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import ru.spbgut.airline.repository.InMemoryFlightRepository

class FlightServiceTest {
    private val repository = InMemoryFlightRepository()
    private val service = FlightService(repository)

    @Test
    fun `creates flight`() {
        val flight = service.createFlight("SU100", "LED", "SVO", 120, 8500)
        assertEquals("SU100", flight.flightNumber)
    }
}
