package bookstore.book.storage

import bookstore.book.Book
import bookstore.book.Ean
import kotlin.uuid.Uuid

data class BookEntity(
    val id: Uuid = Uuid.random(),
    val ean: Ean,
    val title: String,
    val author: String
) {
  fun toBook() = Book(ean, title, author)
}

fun Book.toEntity(id: Uuid = Uuid.random()) = BookEntity(id, ean, title, author)