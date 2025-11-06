package bookstore.book

import bookstore.book.storage.BookStorage
import org.springframework.stereotype.Service

@Service
class BookFinder(private val bookStorage: BookStorage) {
    fun findByTitle(title: String): Book? = bookStorage.getBookByTitle(title)
    fun findByEan(ean: Ean): Book? = bookStorage.getBookByEan(ean)
}

@JvmInline
value class Ean(val value: String)

data class Book(
    val ean: Ean,
    val title: String,
    val author: String
)