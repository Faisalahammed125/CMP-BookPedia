package com.faisal.bookpedia.book.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchBookResponseDto(
    @SerialName("books") val results: List<List<SearchedBookDto>>
)
