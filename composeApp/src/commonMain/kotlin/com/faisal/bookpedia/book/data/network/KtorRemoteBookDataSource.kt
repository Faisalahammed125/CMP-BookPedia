package com.faisal.bookpedia.book.data.network

import com.faisal.bookpedia.book.data.dto.SearchBookResponseDto
import com.faisal.bookpedia.core.data.safeCall
import com.faisal.bookpedia.core.domain.DataError
import com.faisal.bookpedia.core.domain.Result
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter

private const val BASE_URL = "https://openlibrary.org"

class KtorRemoteBookDataSource(
    private val httpClient: HttpClient
) : RemoteBookDataSource {
    override suspend fun searchBooks(
        query: String,
        resultLimit: Int?
    ): Result<SearchBookResponseDto, DataError.Remote> {
        return safeCall<SearchBookResponseDto> {
            httpClient.get("$BASE_URL/search.json") {
                parameter("q", query)
                parameter("limit", resultLimit)
                parameter("language", "eng")
                parameter(
                    "fields",
                    "key,title,author_name,author_key,cover_edition_key,cover_i,ratings_average,ratings_count,first_publish_year,language,number_of_pages_median,edition_count"
                )
            }
        }
    }
}