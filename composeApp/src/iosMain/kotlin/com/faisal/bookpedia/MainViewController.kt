package com.faisal.bookpedia

import androidx.compose.ui.window.ComposeUIViewController
import com.faisal.bookpedia.core.di.initKoin
import com.mmk.kmpnotifier.notification.NotifierManager
import com.mmk.kmpnotifier.notification.configuration.NotificationPlatformConfiguration

fun MainViewController() = ComposeUIViewController {
    // Initialize NotifierManager for iOS
    NotifierManager.initialize(
        configuration = NotificationPlatformConfiguration.Ios(
            showPushNotification = true,
            askNotificationPermissionOnStart = false
        )
    )
    
    initKoin()
    App()
}