package com.faisal.bookpedia.core.notification

import com.mmk.kmpnotifier.notification.PayloadData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

/**
 * Helper class to set up notification listeners globally in the app
 * Use this in your App.kt or main initialization code
 */
class NotificationHelper(
    private val notificationService: NotificationService,
    private val scope: CoroutineScope,
    private val onNavigateToBook: (bookId: Long) -> Unit = {},
    private val onNavigateToFavorites: () -> Unit = {}
) {
    
    fun initialize() {
        setupTokenListener()
        setupPushNotificationListener()
        setupNotificationClickListener()
        requestPermissionIfNeeded()
    }
    
    /**
     * Listen for FCM token updates and handle them
     */
    private fun setupTokenListener() {
        notificationService.onTokenUpdate { token ->
            println("📱 FCM Token received: $token")
            // TODO: Send token to your backend server
            scope.launch {
                sendTokenToBackend(token)
            }
        }
    }
    
    /**
     * Listen for push notifications when app is in foreground
     */
    private fun setupPushNotificationListener() {
        notificationService.onReceivePushNotification { title, body, data ->
            println("🔔 Push Notification received:")
            println("   Title: $title")
            println("   Body: $body")
            println("   Data: $data")
            
            // You can show a custom in-app notification UI here
            // or let the system notification show
        }
    }
    
    /**
     * Handle notification clicks and perform navigation
     */
    private fun setupNotificationClickListener() {
        notificationService.onNotificationClicked { data ->
            println("👆 Notification clicked with data: $data")
            handleNotificationNavigation(data)
        }
    }
    
    /**
     * Request notification permission on app start if needed
     */
    private fun requestPermissionIfNeeded() {
        scope.launch {
            val hasPermission = notificationService.hasPermission()
            if (!hasPermission) {
                println("⚠️ Notification permission not granted")
                // You can request permission here or wait for user action
                // val granted = notificationService.requestPermission()
            } else {
                println("✅ Notification permission granted")
                // Get FCM token for push notifications
                val token = notificationService.getToken()
                println("📱 Current FCM Token: $token")
            }
        }
    }
    
    /**
     * Handle navigation based on notification data
     */
    private fun handleNotificationNavigation(data: PayloadData) {
        val action = data.get("action") as? String
        
        when (action) {
            "open_book" -> {
                val bookIdStr = data.get("bookId") as? String
                val bookId = bookIdStr?.toLongOrNull()
                bookId?.let { onNavigateToBook(it) }
            }
            "open_favorites" -> {
                onNavigateToFavorites()
            }
            else -> {
                println("Unknown notification action: $action")
            }
        }
    }
    
    /**
     * Send FCM token to your backend server
     */
    private suspend fun sendTokenToBackend(token: String) {
        // TODO: Implement your backend API call
        println("🚀 Sending token to backend: $token")
        // Example:
        // backendApi.registerDeviceToken(token)
    }
}

/**
 * Example extension function to send common notifications
 */
object NotificationTemplates {
    
    fun NotificationService.sendBookAddedToFavorites(bookTitle: String) {
        sendLocalNotification(
            title = "Added to Favorites ❤️",
            body = "$bookTitle has been added to your favorites!"
        )
    }
    
    fun NotificationService.sendBookRecommendation(bookTitle: String, author: String) {
        sendLocalNotification(
            title = "New Recommendation 📚",
            body = "Check out '$bookTitle' by $author"
        )
    }
    
    fun NotificationService.sendReadingReminder() {
        sendLocalNotification(
            title = "Time to Read! 📖",
            body = "Continue reading where you left off"
        )
    }
    
    fun NotificationService.sendNewBookArrival(bookTitle: String) {
        sendLocalNotification(
            title = "New Book Available 🎉",
            body = "$bookTitle is now in the catalog"
        )
    }
    
    fun NotificationService.sendSearchComplete(resultCount: Int) {
        sendLocalNotification(
            title = "Search Complete",
            body = "Found $resultCount books matching your search"
        )
    }
}

