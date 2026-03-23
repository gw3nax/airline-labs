package ru.spbgut.airline.domain

data class Booking(
    val userId: Long,
    val flightId: Long,
    val seats: Int,
    val totalPrice: Int,
    val fareType: String
)
