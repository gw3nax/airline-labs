package ru.spbgut.airline.repository

import ru.spbgut.airline.domain.Booking

interface BookingRepository {
    fun save(booking: Booking): Booking
    fun findByUser(userId: Long): List<Booking>
}
