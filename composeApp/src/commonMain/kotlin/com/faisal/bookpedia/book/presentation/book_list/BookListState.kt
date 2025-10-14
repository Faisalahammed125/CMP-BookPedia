package com.faisal.bookpedia.book.presentation.book_list

import com.faisal.bookpedia.book.domain.Book
import com.faisal.bookpedia.core.presentation.UiText

data class BookListState(
    val searchQuery: String = "kotlin",
    val searchResult: List<Book> = emptyList(),
    val favoriteBooks: List<Book> = emptyList(),
    val isLoading: Boolean = true,
    val selectedTabIndex: Int = 0,
    val errorMessage: UiText? = null,
)

private val books = (1..100).map {
    Book(
        id = it.toLong(),
        title = "Book $it",
        subTitle = "Sub Title $it",
        imageUrl = "https://unsplash.com/photos/man-in-black-crew-neck-t-shirt-using-black-laptop-computer-b9-odQi5oDo",
        authors = listOf("Philipp Lackner"),
        description = "Description $it",
        firstPublishYear = null,
        averageRating = 4.67854,
        numPages = 100,
    )
}
