package com.faisal.bookpedia.book.domain.repository

import com.faisal.bookpedia.book.domain.Book
import com.faisal.bookpedia.core.domain.DataError
import com.faisal.bookpedia.core.domain.Result

interface BookRepository {
    suspend fun searchBooks(query: String): Result<List<Book>, DataError.Remote>
}