package com.faisal.bookpedia.book.presentation.book_detail

import androidx.lifecycle.ViewModel
import com.faisal.bookpedia.book.domain.BookCache
import com.faisal.bookpedia.book.domain.repository.BookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class BookDetailViewModel(
    private val bookId: String,
    private val bookRepository: BookRepository
) : ViewModel() {
    
    private val _state = MutableStateFlow(BookDetailState())
    val state = _state.asStateFlow()
    
    init {
        // Get book from cache
        val book = BookCache.get(bookId)
        _state.update {
            it.copy(
                isLoading = false,
                book = book
            )
        }
        
        // TODO: In the future, fetch full book details from API if needed
        // For now, we display the data we already have from the search results
    }
    
    fun onAction(action: BookDetailAction) {
        when (action) {
            BookDetailAction.OnBackClick -> {
                // Handled in UI layer
            }
            BookDetailAction.OnFavoriteClick -> {
                _state.update {
                    it.copy(isFavorite = !it.isFavorite)
                }
                // TODO: Persist favorite status to local database
            }
        }
    }
}

