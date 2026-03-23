package ru.spbgut.airline.api.dto

data class CreateFlightRequest(
    val flightNumber: String,
    val origin: String,
    val destination: String,
    val availableSeats: Int,
    val basePrice: Int
)
