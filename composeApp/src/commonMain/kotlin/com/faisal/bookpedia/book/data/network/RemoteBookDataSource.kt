package com.faisal.bookpedia.book.data.network

import com.faisal.bookpedia.book.data.dto.SearchBookResponseDto
import com.faisal.bookpedia.core.domain.DataError
import com.faisal.bookpedia.core.domain.Result

interface RemoteBookDataSource {
    suspend fun searchBooks(
        query: String,
        resultLimit: Int? = null
    ): Result<SearchBookResponseDto, DataError.Remote>
}