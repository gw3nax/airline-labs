package ru.spbgut.airline.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import ru.spbgut.airline.domain.Booking
import ru.spbgut.airline.repository.InMemoryBookingRepository

class FareRecommendationServiceTest {
    private val repository = InMemoryBookingRepository()
    private val service = FareRecommendationService(repository)

    @Test
    fun `returns economy when no bookings exist`() {
        assertEquals("ECONOMY", service.recommendFare(1))
    }

    @Test
    fun `returns business for multi seat bookings`() {
        repository.save(Booking(1, 1, 2, 17000, "BUSINESS"))
        repository.save(Booking(1, 2, 3, 36000, "BUSINESS"))
        assertEquals("BUSINESS", service.recommendFare(1))
    }
}
