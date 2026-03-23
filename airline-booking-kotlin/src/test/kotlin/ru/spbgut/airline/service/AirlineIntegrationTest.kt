package ru.spbgut.airline.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import ru.spbgut.airline.domain.UserRole

@SpringBootTest
class AirlineIntegrationTest(
    @Autowired private val authService: AuthService,
    @Autowired private val flightService: FlightService,
    @Autowired private val bookingService: BookingService,
    @Autowired private val fareRecommendationService: FareRecommendationService
) {
    @Test
    fun `passenger can complete booking flow`() {
        authService.register("agent@example.com", "Password1", UserRole.AGENT)
        val passenger = authService.register("passenger.integration@example.com", "Password1", UserRole.PASSENGER)
        val flight = flightService.createFlight("SU321", "LED", "AER", 80, 9300)
        bookingService.createBooking(passenger.id, flight.id, 2, "BUSINESS")
        val recommendation = fareRecommendationService.recommendFare(passenger.id)
        assertEquals("BUSINESS", recommendation)
    }
}
