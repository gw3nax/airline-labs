package ru.spbgut.airline.api

import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import ru.spbgut.airline.api.dto.LoginRequest
import ru.spbgut.airline.api.dto.RegisterRequest
import ru.spbgut.airline.domain.User
import ru.spbgut.airline.service.AuthService

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val authService: AuthService
) {
    @PostMapping("/register")
    fun register(@RequestBody request: RegisterRequest): User = authService.register(request.email, request.password, request.role)

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): User = authService.login(request.email, request.password)
}
