package ru.spbgut.airline.service

import org.springframework.stereotype.Service
import ru.spbgut.airline.repository.BookingRepository

@Service
class FareRecommendationService(
    private val bookingRepository: BookingRepository
) {
    fun recommendFare(userId: Long): String {
        val bookings = bookingRepository.findByUser(userId)
        if (bookings.isEmpty()) return "ECONOMY"
        val averageSeats = bookings.map { it.seats }.average()
        return if (averageSeats >= 2.0) "BUSINESS" else "ECONOMY"
    }
}
