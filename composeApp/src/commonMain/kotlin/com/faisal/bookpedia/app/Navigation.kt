package com.faisal.bookpedia.app

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.faisal.bookpedia.book.domain.BookCache
import com.faisal.bookpedia.book.presentation.book_detail.BookDetailScreenRoot
import com.faisal.bookpedia.book.presentation.book_list.BookListScreenRoot
import com.faisal.bookpedia.splash.presentation.SplashScreen

@Composable
fun NavigationRoot(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = Route.Splash
    ) {
        composable<Route.Splash> {
            SplashScreen(
                onTimeout = {
                    navController.popBackStack()
                    navController.navigate(Route.BookList)
                }
            )
        }

        composable<Route.BookList> {
            BookListScreenRoot(
                onBookClick = { book ->
                    // Cache the book data for the detail screen
                    BookCache.put(book)
                    navController.navigate(Route.BookDetail(bookId = book.id))
                }
            )
        }

        composable<Route.BookDetail>(
            enterTransition = {
                slideInHorizontally { initialOffset ->
                    initialOffset
                }
            },
            exitTransition = {
                slideOutHorizontally { initialOffset ->
                    initialOffset
                }
            }
        ) { backStackEntry ->
            val route = backStackEntry.toRoute<Route.BookDetail>()
            BookDetailScreenRoot(
                bookId = route.bookId,
                onBackClick = {
                    navController.navigateUp()
                }
            )
        }
    }
}

