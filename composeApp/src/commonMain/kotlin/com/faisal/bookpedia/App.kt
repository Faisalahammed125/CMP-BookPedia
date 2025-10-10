package com.faisal.bookpedia

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.faisal.bookpedia.book.data.network.KtorRemoteBookDataSource
import com.faisal.bookpedia.book.data.repository.BookRepositoryImpl
import com.faisal.bookpedia.book.presentation.book_list.BookListScreenRoot
import com.faisal.bookpedia.book.presentation.book_list.BookListViewModel
import com.faisal.bookpedia.core.data.HttpClientFactory
import com.faisal.bookpedia.splash.presentation.SplashScreen
import io.ktor.client.engine.HttpClientEngine
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App(engine: HttpClientEngine) {
    var showSplash by remember { mutableStateOf(true) }
    MaterialTheme {
        if (showSplash) {
            SplashScreen { showSplash = false }
        } else {
            BookListScreenRoot(
                viewModel = remember {
                    BookListViewModel(
                        bookRepository = BookRepositoryImpl(
                            remoteBookDataSource = KtorRemoteBookDataSource(
                                httpClient = HttpClientFactory.create(engine = engine)
                            )
                        )
                    )
                },
                onBookClick = {

                }
            )
        }
    }
}