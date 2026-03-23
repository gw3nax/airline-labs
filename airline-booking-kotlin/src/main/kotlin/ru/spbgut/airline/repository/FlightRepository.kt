package ru.spbgut.airline.repository

import ru.spbgut.airline.domain.Flight

interface FlightRepository {
    fun save(flight: Flight): Flight
    fun findById(id: Long): Flight?
    fun findAll(): List<Flight>
}
