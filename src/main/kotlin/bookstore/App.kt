package bookstore

import bookstore.purchase.BookPurchaseRegistrar
import bookstore.user.Email
import bookstore.user.UserRegistrar
import org.springframework.beans.factory.getBean
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class App

fun main(args: Array<String>) {
    val ctx = runApplication<App>(*args)
    val userRegistrar = ctx.getBean<UserRegistrar>()
    val bookPurchaseRegistrar = ctx.getBean<BookPurchaseRegistrar>()

    val alice = userRegistrar.registerUser("Alice", Email("alice@example.com"))
    if (alice != null) bookPurchaseRegistrar.purchaseBook(alice, "Brave New World")
}
