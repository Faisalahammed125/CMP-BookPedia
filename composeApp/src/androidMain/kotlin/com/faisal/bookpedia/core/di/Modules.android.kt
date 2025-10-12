package com.faisal.bookpedia.core.di

import com.faisal.bookpedia.core.util.Logger
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.okhttp.OkHttp
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Android-specific module
 * Provides Android platform implementations
 */
actual val platformModule: Module = module {
    Logger.d("Koin", "Initializing Android platformModule")
    // OkHttp engine for Android
    single<HttpClientEngine> {
        OkHttp.create()
    }
    Logger.d("Koin", "Android platformModule initialized")
}


