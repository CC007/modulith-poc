package bookstore.user.storage

import bookstore.user.Email
import kotlin.uuid.Uuid

private val userDatabase = mutableMapOf<Uuid, UserEntity>()

fun save(user: UserEntity): UserEntity {
    userDatabase[user.id] = user
    return user
}

fun findById(id: Uuid): UserEntity? = userDatabase[id]
fun findByEmail(email: Email): UserEntity? = userDatabase.values.find { it.email == email }
fun findByName(name: String): UserEntity? = userDatabase.values.find { it.name == name }