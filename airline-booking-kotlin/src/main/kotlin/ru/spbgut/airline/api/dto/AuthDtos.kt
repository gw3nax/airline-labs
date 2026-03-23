package ru.spbgut.airline.api.dto

import ru.spbgut.airline.domain.UserRole

data class RegisterRequest(
    val email: String,
    val password: String,
    val role: UserRole
)

data class LoginRequest(
    val email: String,
    val password: String
)
