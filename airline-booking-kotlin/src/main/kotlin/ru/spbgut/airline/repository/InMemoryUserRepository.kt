package ru.spbgut.airline.repository

import org.springframework.stereotype.Repository
import ru.spbgut.airline.domain.User
import java.util.concurrent.ConcurrentHashMap

@Repository
class InMemoryUserRepository : UserRepository {
    private val users = ConcurrentHashMap<Long, User>()

    override fun save(user: User): User {
        users[user.id] = user
        return user
    }

    override fun findByEmail(email: String): User? = users.values.firstOrNull { it.email == email }

    override fun findById(id: Long): User? = users[id]
}
