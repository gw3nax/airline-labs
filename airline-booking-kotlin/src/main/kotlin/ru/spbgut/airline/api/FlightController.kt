package ru.spbgut.airline.api

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import ru.spbgut.airline.api.dto.CreateFlightRequest
import ru.spbgut.airline.domain.Flight
import ru.spbgut.airline.service.FlightService

@RestController
@RequestMapping("/api/flights")
class FlightController(
    private val flightService: FlightService
) {
    @PostMapping
    fun createFlight(@RequestBody request: CreateFlightRequest): Flight =
        flightService.createFlight(request.flightNumber, request.origin, request.destination, request.availableSeats, request.basePrice)

    @GetMapping("/{flightId}")
    fun getFlight(@PathVariable flightId: Long): Flight? = flightService.findFlight(flightId)
}
