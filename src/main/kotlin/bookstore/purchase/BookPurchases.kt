package bookstore.purchase

import bookstore.book.Book
import bookstore.book.BookFinder
import bookstore.book.Ean
import bookstore.purchase.storage.PurchaseStorage
import bookstore.user.Email
import bookstore.user.User
import org.springframework.stereotype.Service


@Service
class BookPurchaseRegistrar(
    private val bookFinder: BookFinder,
    private val purchaseStorage: PurchaseStorage
) {
    fun purchaseBook(user: User, title: String): Book? {
        val book = bookFinder.findByTitle(title) ?: return null
        val purchaseSuccessful = purchaseStorage.storePurchase(user, book)
        if (!purchaseSuccessful) return null
        println("User ${user.name} successfully purchased the book '${book.title}' by ${book.author}")
        return book
    }

    fun listPurchases(user: User): List<Book> = purchaseStorage.getPurchases(user)
}


typealias Purchase = Pair<Email, Ean>