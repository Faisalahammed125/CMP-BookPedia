package com.faisal.bookpedia

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.faisal.bookpedia.book.presentation.book_list.BookListScreenRoot
import com.faisal.bookpedia.book.presentation.book_list.BookListViewModel
import com.faisal.bookpedia.splash.presentation.SplashScreen
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App() {
    var showSplash by remember { mutableStateOf(true) }
    MaterialTheme {
        if (showSplash) {
            SplashScreen { showSplash = false }
        } else {
            BookListScreenRoot(
                viewModel = koinViewModel<BookListViewModel>(),
                onBookClick = {
                    // TODO: Navigate to book details
                }
            )
        }
    }
}