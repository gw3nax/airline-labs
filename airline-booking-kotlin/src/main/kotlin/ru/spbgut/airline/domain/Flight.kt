package ru.spbgut.airline.domain

data class Flight(
    val id: Long,
    val flightNumber: String,
    val origin: String,
    val destination: String,
    val availableSeats: Int,
    val basePrice: Int
)
