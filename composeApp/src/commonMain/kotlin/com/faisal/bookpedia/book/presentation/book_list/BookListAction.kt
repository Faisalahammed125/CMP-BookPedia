package com.faisal.bookpedia.book.presentation.book_list

import com.faisal.bookpedia.book.domain.Book

sealed interface BookListAction {
    data class onSearchQueryChange(val query: String) : BookListAction
    data class onBookClick(val book: Book) : BookListAction
    data class onTabSelected(val tabIndex: Int) : BookListAction
}