package bookstore.purchase.storage

import bookstore.book.Ean
import bookstore.purchase.Purchase
import bookstore.user.Email


private val purchaseDatabase = mutableListOf<Purchase>()

fun save(email: Email, ean: Ean) {
  purchaseDatabase += email to ean
}
fun findAllByEmail(email: Email): List<Purchase> = purchaseDatabase.filter { it.first == email }
fun findAllByEan(ean: Ean): List<Purchase> = purchaseDatabase.filter { it.second == ean }