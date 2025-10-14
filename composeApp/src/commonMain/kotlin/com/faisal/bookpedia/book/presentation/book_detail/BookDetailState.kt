package com.faisal.bookpedia.book.presentation.book_detail

import com.faisal.bookpedia.book.domain.Book
import com.faisal.bookpedia.core.presentation.UiText

data class BookDetailState(
    val isLoading: Boolean = true,
    val isFavorite: Boolean = false,
    val book: Book? = null,
    val errorMessage: UiText? = null
)


