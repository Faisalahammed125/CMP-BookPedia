package com.faisal.bookpedia.book.data.network

import com.faisal.bookpedia.book.data.dto.BookDetailsDto
import com.faisal.bookpedia.book.data.dto.SearchBookResponseDto
import com.faisal.bookpedia.core.domain.DataError
import com.faisal.bookpedia.core.domain.Result

interface RemoteBookDataSource {
    suspend fun searchBooks(
        query: String,
    ): Result<SearchBookResponseDto, DataError.Remote>

    suspend fun getBookDetails(
        bookId: Long,
    ): Result<BookDetailsDto, DataError.Remote>
}