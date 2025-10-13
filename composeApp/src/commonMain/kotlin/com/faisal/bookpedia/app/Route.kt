package com.faisal.bookpedia.app

import kotlinx.serialization.Serializable

sealed interface Route {

    @Serializable
    data object Splash : Route

    @Serializable
    data object BookList : Route

    @Serializable
    data class BookDetail(val bookId: String) : Route
}


