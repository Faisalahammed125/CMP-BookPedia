package com.faisal.bookpedia

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cmp_bookpedia.composeapp.generated.resources.Res
import cmp_bookpedia.composeapp.generated.resources.bookpedia_logo
import coil3.compose.AsyncImage
import coil3.compose.rememberAsyncImagePainter
import coil3.request.ImageRequest
import com.faisal.bookpedia.book.data.network.KtorRemoteBookDataSource
import com.faisal.bookpedia.book.data.repository.BookRepositoryImpl
import com.faisal.bookpedia.book.presentation.book_list.BookListScreenRoot
import com.faisal.bookpedia.book.presentation.book_list.BookListViewModel
import com.faisal.bookpedia.core.data.HttpClientFactory
import io.ktor.client.engine.HttpClientEngine
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@OptIn(ExperimentalResourceApi::class)
@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    var showSplash by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        delay(2000) // 2 seconds
        showSplash = false
        onTimeout()
    }
    if (showSplash) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Show logo image
                AsyncImage(
                    model = Res.getUri("drawable/bookpedia_logo.svg"),
                    contentDescription = "Bookpedia Logo",
                    modifier = Modifier.height(120.dp)
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("Bookpedia", style = MaterialTheme.typography.headlineMedium)
            }
        }
    }
}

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