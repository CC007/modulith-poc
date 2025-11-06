package bookstore.user

import bookstore.user.storage.UserStorage
import org.springframework.stereotype.Service

@Service
class UserRegistrar(
    private val userStorage: UserStorage
) {
    fun registerUser(name: String, email: Email): User? {
        if (!validateRegistration(name, email)) return null
        val user = userStorage.storeUser(User(name, email))
        println("User ${user.name} successfully registered with email ${user.email}")
        return user
    }

    fun getUser(name: String): User? = userStorage.getUser(name)
}

private fun validateRegistration(name: String, email: Email): Boolean {
  return name.isNotBlank() && email.value.contains("@")
}

@JvmInline
value class Email(val value: String)

data class User(
  val name: String,
  val email: Email
)