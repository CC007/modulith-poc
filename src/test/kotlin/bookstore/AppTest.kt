package bookstore

import bookstore.book.Book
import bookstore.book.Ean
import bookstore.purchase.BookPurchaseRegistrar
import bookstore.user.Email
import bookstore.user.UserRegistrar
import org.junit.jupiter.api.Assumptions
import org.junit.jupiter.api.Assumptions.assumeTrue
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertTrue

@SpringBootTest
class AppTest(
    @param:Autowired private val userRegistrar: UserRegistrar,
    @param:Autowired private val bookPurchaseRegistrar: BookPurchaseRegistrar,
) {

    @Test
    fun contextLoads() {
    }

    @Test
    fun userIsAdded() {
        userRegistrar.registerUser("Alice", Email("alice@example.com"))

        val user = userRegistrar.getUser("Alice")

        assertTrue(user != null)
    }

    @Test
    fun purchaseIsMade() {
        val alice = userRegistrar.registerUser("Alice", Email("alice@example.com"))
        if (alice != null) bookPurchaseRegistrar.purchaseBook(alice, "Brave New World")

        val user = userRegistrar.getUser("Alice")
        assumeTrue(user != null)
        val purchases = bookPurchaseRegistrar.listPurchases(user!!)

        assertTrue(purchases.isNotEmpty())
        assertContains(purchases, Book(Ean("9780060850524"), "Brave New World", "Aldous Huxley"))
    }
}
