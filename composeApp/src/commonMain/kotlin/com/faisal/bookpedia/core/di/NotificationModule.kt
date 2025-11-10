package com.faisal.bookpedia.core.di

import com.faisal.bookpedia.core.notification.NotificationInitViewModel
import com.faisal.bookpedia.core.notification.NotificationService
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

/**
 * Notification module
 * Provides notification-related dependencies
 */
val notificationModule = module {
    // Single instance of NotificationService throughout the app lifecycle
    single { NotificationService() }
    
    // ViewModel for notification initialization
    viewModelOf(::NotificationInitViewModel)
}

