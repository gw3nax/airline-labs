package ru.spbgut.airline.api.dto

data class CreateBookingRequest(
    val userId: Long,
    val flightId: Long,
    val seats: Int,
    val fareType: String
)
