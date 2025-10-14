package com.faisal.bookpedia.book.data.repository

import com.faisal.bookpedia.book.data.mappers.toBook
import com.faisal.bookpedia.book.data.network.RemoteBookDataSource
import com.faisal.bookpedia.book.domain.Book
import com.faisal.bookpedia.book.domain.repository.BookRepository
import com.faisal.bookpedia.core.domain.DataError
import com.faisal.bookpedia.core.domain.Result
import com.faisal.bookpedia.core.domain.map

class BookRepositoryImpl(
    private val remoteBookDataSource: RemoteBookDataSource
) : BookRepository {
    override suspend fun searchBooks(query: String): Result<List<Book>, DataError.Remote> {
        return remoteBookDataSource.searchBooks(query).map { dto ->
            dto.results.flatten().map {
                it.toBook()
            }
        }
    }

    override suspend fun getBookDetails(bookId: Long): Result<Book, DataError.Remote> {
        return remoteBookDataSource.getBookDetails(bookId).map { dto ->
            dto.toBook()
        }
    }
}