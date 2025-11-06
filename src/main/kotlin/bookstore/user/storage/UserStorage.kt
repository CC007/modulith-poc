package bookstore.user.storage

import bookstore.user.User
import org.springframework.stereotype.Service

@Service
class UserStorage {

    fun storeUser(newUser: User): User {
        return save(newUser.toEntity()).toUser()
    }

    fun getUser(name: String): User? = findByName(name)?.toUser()
}