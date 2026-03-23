package ru.spbgut.airline.service

import org.springframework.stereotype.Service
import ru.spbgut.airline.domain.User
import ru.spbgut.airline.domain.UserRole
import ru.spbgut.airline.repository.UserRepository
import java.util.concurrent.atomic.AtomicLong

@Service
class AuthService(
    private val userRepository: UserRepository
) {
    private val userIdSequence = AtomicLong(0)

    fun register(email: String, password: String, role: UserRole): User {
        require(email.contains("@")) { "Некорректный email" }
        require(password.length in 8..32) { "Пароль должен содержать от 8 до 32 символов" }
        require(userRepository.findByEmail(email) == null) { "Пользователь уже существует" }

        return userRepository.save(
            User(userIdSequence.incrementAndGet(), email, password, role)
        )
    }

    fun login(email: String, password: String): User {
        val user = userRepository.findByEmail(email) ?: error("Пользователь не найден")
        require(user.password == password) { "Неверный пароль" }
        return user
    }
}
