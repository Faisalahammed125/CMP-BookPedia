package com.faisal.bookpedia.book.domain

/**
 * Simple in-memory cache for books
 * Used to pass book data between list and detail screens
 */
object BookCache {
    private val books = mutableMapOf<String, Book>()
    
    fun put(book: Book) {
        books[book.id] = book
    }
    
    fun get(bookId: String): Book? {
        return books[bookId]
    }
    
    fun clear() {
        books.clear()
    }
}


