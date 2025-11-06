package bookstore.book.storage

import bookstore.book.Ean
import kotlin.uuid.Uuid

private val availableBooks = setOf(
  BookEntity(ean = Ean("9780451524935"), title = "1984", author = "George Orwell"),
  BookEntity(ean = Ean("9780060850524"), title = "Brave New World", author = "Aldous Huxley"),
  BookEntity(ean = Ean("9781451673319"), title = "Fahrenheit 451", author = "Ray Bradbury"),
  BookEntity(ean = Ean("9780385490818"), title = "The Handmaid's Tale", author = "Margaret Atwood"),
  BookEntity(ean = Ean("9780316769488"), title = "The Catcher in the Rye", author = "J.D. Salinger")
)

fun findAll(): Set<BookEntity> = availableBooks
fun findAllByAuthor(author: String): Set<BookEntity> = availableBooks.filter { it.author == author }.toSet()

fun findById(id: Uuid): BookEntity? = availableBooks.find { it.id == id }
fun findByEan(ean: Ean): BookEntity? = availableBooks.find { it.ean == ean }
fun findByTitle(title: String): BookEntity? = availableBooks.find { it.title == title }
