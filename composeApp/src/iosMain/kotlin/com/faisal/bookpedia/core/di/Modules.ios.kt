package com.faisal.bookpedia.core.di

import com.faisal.bookpedia.core.util.Logger
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.darwin.Darwin
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * iOS-specific module
 * Provides iOS platform implementations
 */
actual val platformModule: Module = module {
    Logger.d("Koin", "Initializing iOS platformModule")
    // Darwin engine for iOS
    single<HttpClientEngine> {
        Darwin.create()
    }
    Logger.d("Koin", "iOS platformModule initialized")
}


