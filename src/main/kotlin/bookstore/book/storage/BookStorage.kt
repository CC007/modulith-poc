package bookstore.book.storage

import bookstore.book.Book
import bookstore.book.Ean
import org.springframework.stereotype.Service

@Service
class BookStorage {
    fun getBookByTitle(title: String): Book? = findByTitle(title)?.toBook()
    fun getBookByEan(ean: Ean): Book? = findByEan(ean)?.toBook()
}