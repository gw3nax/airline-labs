package ru.spbgut.airline.service

import org.springframework.stereotype.Service
import ru.spbgut.airline.domain.Flight
import ru.spbgut.airline.repository.FlightRepository
import java.util.concurrent.atomic.AtomicLong

@Service
class FlightService(
    private val flightRepository: FlightRepository
) {
    private val flightIdSequence = AtomicLong(0)

    fun createFlight(flightNumber: String, origin: String, destination: String, availableSeats: Int, basePrice: Int): Flight {
        require(flightNumber.isNotBlank()) { "Номер рейса обязателен" }
        require(origin.isNotBlank() && destination.isNotBlank()) { "Маршрут должен быть заполнен" }
        require(availableSeats > 0) { "Количество мест должно быть положительным" }
        require(basePrice > 0) { "Цена должна быть положительной" }

        return flightRepository.save(
            Flight(flightIdSequence.incrementAndGet(), flightNumber, origin, destination, availableSeats, basePrice)
        )
    }

    fun findFlight(flightId: Long): Flight? = flightRepository.findById(flightId)
}
