package ru.spbgut.airline.repository

import ru.spbgut.airline.domain.User

interface UserRepository {
    fun save(user: User): User
    fun findByEmail(email: String): User?
    fun findById(id: Long): User?
}
