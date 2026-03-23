package ru.spbgut.airline.service

import org.springframework.stereotype.Component

@Component
class ConsoleNotificationGateway : NotificationGateway {
    override fun sendBooking(userId: Long, flightId: Long, message: String) {
        println("Notify user=$userId flight=$flightId message=$message")
    }
}
