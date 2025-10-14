package com.faisal.bookpedia.book.di

import com.faisal.bookpedia.BuildKonfig
import com.faisal.bookpedia.book.data.network.KtorRemoteBookDataSource
import com.faisal.bookpedia.book.data.network.RemoteBookDataSource
import com.faisal.bookpedia.book.data.repository.BookRepositoryImpl
import com.faisal.bookpedia.book.domain.repository.BookRepository
import com.faisal.bookpedia.book.presentation.book_detail.BookDetailViewModel
import com.faisal.bookpedia.book.presentation.book_list.BookListViewModel
import com.faisal.bookpedia.core.util.Logger
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

/**
 * Book feature module
 * Contains all dependencies related to book search and display
 *
 * Organized by layers:
 * - Data: Remote data sources and repositories
 * - Domain: Repository  interfaces (abstraction)
 * - Presentation: ViewModels
 */
val bookModule = module {

    Logger.d("Koin", "Initializing bookModule")
    // Data Layer
    // Single instance of remote data source (network calls)
    single<RemoteBookDataSource> {
        KtorRemoteBookDataSource(
            httpClient = get(),
            baseUrl = BuildKonfig.BASE_URL,
            apiKey = BuildKonfig.API_KEY
        )
    }

    // Single instance of repository (business logic + data coordination)
    singleOf(::BookRepositoryImpl).bind<BookRepository>()

    // Presentation Layer
    // ViewModels - factory scope (new instance per screen)
    viewModelOf(::BookListViewModel)
    viewModelOf(::BookDetailViewModel)
    Logger.d("Koin", "bookModule initialized")
}


