package ru.spbgut.airline.repository

import org.springframework.stereotype.Repository
import ru.spbgut.airline.domain.Flight
import java.util.concurrent.ConcurrentHashMap

@Repository
class InMemoryFlightRepository : FlightRepository {
    private val flights = ConcurrentHashMap<Long, Flight>()

    override fun save(flight: Flight): Flight {
        flights[flight.id] = flight
        return flight
    }

    override fun findById(id: Long): Flight? = flights[id]

    override fun findAll(): List<Flight> = flights.values.sortedBy { it.id }
}
