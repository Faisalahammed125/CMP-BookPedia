package com.faisal.bookpedia.core.di

import com.faisal.bookpedia.book.di.bookModule
import org.koin.core.module.Module

/**
 * Platform-specific module
 * Provides platform-specific dependencies (HttpClientEngine, etc.)
 */
expect val platformModule: Module

/**
 * List of all application modules
 * This is the single source of truth for DI configuration
 * 
 * Modules are organized by:
 * - Platform: Platform-specific implementations (Android/iOS)
 * - Network: HTTP client and networking
 * - Core: Core services (Notifications, etc.)
 * - Features: Feature-specific modules (Book, etc.)
 */
fun appModules() = listOf(
    platformModule,
    networkModule,
    notificationModule,
    bookModule
)

