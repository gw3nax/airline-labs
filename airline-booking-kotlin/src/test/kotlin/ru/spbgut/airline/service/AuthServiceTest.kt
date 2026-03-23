package ru.spbgut.airline.service

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.Test
import ru.spbgut.airline.domain.UserRole
import ru.spbgut.airline.repository.InMemoryUserRepository

class AuthServiceTest {
    private val repository = InMemoryUserRepository()
    private val service = AuthService(repository)

    @Test
    fun `registers passenger`() {
        val user = service.register("passenger@example.com", "Password1", UserRole.PASSENGER)
        assertEquals(UserRole.PASSENGER, user.role)
    }

    @Test
    fun `rejects invalid email`() {
        assertThrows(IllegalArgumentException::class.java) {
            service.register("passenger.example.com", "Password1", UserRole.PASSENGER)
        }
    }
}
