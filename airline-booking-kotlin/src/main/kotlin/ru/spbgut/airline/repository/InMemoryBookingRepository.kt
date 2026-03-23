package ru.spbgut.airline.repository

import org.springframework.stereotype.Repository
import ru.spbgut.airline.domain.Booking
import java.util.concurrent.CopyOnWriteArrayList

@Repository
class InMemoryBookingRepository : BookingRepository {
    private val bookings = CopyOnWriteArrayList<Booking>()

    override fun save(booking: Booking): Booking {
        bookings += booking
        return booking
    }

    override fun findByUser(userId: Long): List<Booking> = bookings.filter { it.userId == userId }
}
