package com.faisal.bookpedia.book.data.network

import com.faisal.bookpedia.book.data.dto.BookDetailsDto
import com.faisal.bookpedia.book.data.dto.SearchBookResponseDto
import com.faisal.bookpedia.core.data.safeCall
import com.faisal.bookpedia.core.domain.DataError
import com.faisal.bookpedia.core.domain.Result
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class KtorRemoteBookDataSource(
    private val httpClient: HttpClient,
    private val baseUrl: String,
    private val apiKey: String,
) : RemoteBookDataSource {
    override suspend fun searchBooks(
        query: String,
    ): Result<SearchBookResponseDto, DataError.Remote> {
        return safeCall<SearchBookResponseDto> {
            httpClient.get("$baseUrl/search-books") {
                parameter("query", query)
                parameter("api-key", apiKey)
            }
        }
    }

    override suspend fun getBookDetails(bookId: Long): Result<BookDetailsDto, DataError.Remote> {
        return safeCall<BookDetailsDto> {
            httpClient.get("$baseUrl/$bookId") {
                parameter("api-key", apiKey)
            }
        }
    }
}