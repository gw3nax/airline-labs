package ru.spbgut.airline.api

import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import ru.spbgut.airline.api.dto.CreateBookingRequest
import ru.spbgut.airline.domain.Booking
import ru.spbgut.airline.service.BookingService

@RestController
@RequestMapping("/api/bookings")
class BookingController(
    private val bookingService: BookingService
) {
    @PostMapping
    fun createBooking(@RequestBody request: CreateBookingRequest): Booking =
        bookingService.createBooking(request.userId, request.flightId, request.seats, request.fareType)
}
