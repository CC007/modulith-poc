package bookstore.user.storage

import bookstore.user.Email
import bookstore.user.User
import kotlin.uuid.Uuid

data class UserEntity(
    val id: Uuid = Uuid.random(),
    val name: String,
    val email: Email
) {
  fun toUser() = User(name, email)
}

fun User.toEntity(id: Uuid = Uuid.random()) = UserEntity(id, name, email)

