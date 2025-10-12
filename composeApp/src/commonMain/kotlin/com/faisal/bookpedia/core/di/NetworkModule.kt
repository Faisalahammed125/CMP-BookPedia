package com.faisal.bookpedia.core.di

import com.faisal.bookpedia.core.data.HttpClientFactory
import com.faisal.bookpedia.core.util.Logger
import io.ktor.client.HttpClient
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

/**
 * Network module providing HTTP client and related dependencies
 */
val networkModule = module {
    Logger.d("Koin", "Initializing networkModule")
    single<HttpClient> {
        HttpClientFactory.create(engine = get())
    }
    Logger.d("Koin", "networkModule initialized")
}


