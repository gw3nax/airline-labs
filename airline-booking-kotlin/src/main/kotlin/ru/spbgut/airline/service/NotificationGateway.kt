package ru.spbgut.airline.service

interface NotificationGateway {
    fun sendBooking(userId: Long, flightId: Long, message: String)
}
