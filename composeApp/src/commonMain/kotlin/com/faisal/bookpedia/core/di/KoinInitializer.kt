package com.faisal.bookpedia.core.di

import com.faisal.bookpedia.core.util.Logger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import org.koin.dsl.KoinAppDeclaration

/**
 * Initialize Koin dependency injection
 * 
 * @param config Optional configuration block for platform-specific setup
 * 
 * Example usage:
 * - Android: initKoin { androidContext(this@Application) }
 * - iOS: initKoin()
 */
fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        // Enable Koin logging for debugging DI issues
        // Use Level.ERROR for production, Level.DEBUG for development
        printLogger(Level.ERROR)
        Logger.d("Koin", "Initializing Koin")
        config?.invoke(this)
        modules(appModules())
        Logger.d("Koin", "Koin initialization completed")
    }
}