package com.faisal.bookpedia.book.domain

data class Book(
    val id: Long,
    val title: String,
    val subTitle: String?,
    val imageUrl: String,
    val authors: List<String>,
    val description: String?,
    val firstPublishYear: String?,
    val averageRating: Double?,
    val numPages: Int?,
)
