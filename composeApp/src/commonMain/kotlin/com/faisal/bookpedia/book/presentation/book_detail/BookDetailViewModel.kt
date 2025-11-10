package com.faisal.bookpedia.book.presentation.book_detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.faisal.bookpedia.book.domain.repository.BookRepository
import com.faisal.bookpedia.core.domain.onError
import com.faisal.bookpedia.core.domain.onSuccess
import com.faisal.bookpedia.core.notification.NotificationService
import com.faisal.bookpedia.core.presentation.toUiText
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BookDetailViewModel(
    private val bookId: Long,
    private val bookRepository: BookRepository,
    private val notificationService: NotificationService
) : ViewModel() {

    private val _state = MutableStateFlow(BookDetailState())
    val state = _state.asStateFlow()

    init {
        getBookDetails()
    }

    private fun getBookDetails() = viewModelScope.launch {
        bookRepository.getBookDetails(bookId)
            .onSuccess { book ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        book = book
                    )
                }
            }
            .onError { error ->
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = error.toUiText()
                    )
                }
            }
    }

    fun onAction(action: BookDetailAction) {
        when (action) {
            BookDetailAction.OnBackClick -> {
                // Handled in UI layer
            }

            BookDetailAction.OnFavoriteClick -> {
                val currentState = _state.value
                val newFavoriteStatus = !currentState.isFavorite
                
                _state.update {
                    it.copy(isFavorite = newFavoriteStatus)
                }
                
                // Send local notification when book is added to favorites
                if (newFavoriteStatus) {
                    viewModelScope.launch {
                        val bookTitle = currentState.book?.title ?: "Book"
                        notificationService.sendLocalNotification(
                            title = "Added to Favorites",
                            body = "$bookTitle has been added to your favorites!"
                        )
                    }
                }
                
                // TODO: Persist favorite status to local database
            }
        }
    }
}

