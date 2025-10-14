package com.faisal.bookpedia.book.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class BookDetailsDto(
    @SerialName("id")val id: Long,
    @SerialName("title")val title: String,
    @SerialName("subtitle") val subtitle: String? = null,
    @SerialName("image") val image: String? = null,
    @SerialName("authors") val authors: List<BookAuthorDto>? = null,
    @SerialName("publish_date") val publishDate: Double? = null,
    @SerialName("number_of_pages") val numberOfPages: Double? = null,
    @SerialName("description") val description: String? = null,
    @SerialName("rating") val rating: BookRatingDto? = null,
)
