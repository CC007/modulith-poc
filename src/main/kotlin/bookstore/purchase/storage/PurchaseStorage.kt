package bookstore.purchase.storage

import bookstore.book.Book
import bookstore.book.BookFinder
import bookstore.user.User
import org.springframework.stereotype.Service

@Service
class PurchaseStorage(private val bookFinder: BookFinder) {

    fun storePurchase(user: User, book: Book): Boolean {
        save(user.email, book.ean)
        return true
    }

    fun getPurchases(user: User): List<Book> =
        findAllByEmail(user.email)
            .map { it.second }
            .mapNotNull { bookFinder.findByEan(it) }
}
