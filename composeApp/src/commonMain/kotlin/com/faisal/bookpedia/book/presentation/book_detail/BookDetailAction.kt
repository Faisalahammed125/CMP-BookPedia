package com.faisal.bookpedia.book.presentation.book_detail

sealed interface BookDetailAction {
    data object OnBackClick : BookDetailAction
    data object OnFavoriteClick : BookDetailAction
}


