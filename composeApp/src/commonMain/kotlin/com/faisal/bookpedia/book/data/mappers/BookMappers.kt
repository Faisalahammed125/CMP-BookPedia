package com.faisal.bookpedia.book.data.mappers

import com.faisal.bookpedia.book.data.dto.BookDetailsDto
import com.faisal.bookpedia.book.data.dto.SearchedBookDto
import com.faisal.bookpedia.book.domain.Book

fun SearchedBookDto.toBook(): Book {
    return Book(
        id = id,
        title = title,
        subTitle = subtitle,
        imageUrl = image ?: "",
        authors = authors?.map { dto -> dto.name } ?: emptyList(),
        description = null,
        averageRating = rating?.average?.toDouble(),
        firstPublishYear = null,
        numPages = null,
    )
}

fun BookDetailsDto.toBook(): Book {
    return Book(
        id = id,
        title = title,
        subTitle = subtitle,
        imageUrl = image ?: "",
        authors = authors?.map { dto -> dto.name } ?: emptyList(),
        description = description,
        averageRating = rating?.average?.toDouble(),
        firstPublishYear = publishDate.toString(),
        numPages = numberOfPages?.toInt(),
    )
}