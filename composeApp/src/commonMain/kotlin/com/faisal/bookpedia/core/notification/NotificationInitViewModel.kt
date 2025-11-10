package com.faisal.bookpedia.core.notification

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.faisal.bookpedia.core.util.Logger
import kotlinx.coroutines.launch

/**
 * ViewModel to handle notification initialization on app startup
 * - Requests notification permission
 * - Handles FCM token retrieval and updates
 * - Sets up notification listeners
 */
class NotificationInitViewModel(
    private val notificationService: NotificationService
) : ViewModel() {

    init {
        initializeNotifications()
    }

    private fun initializeNotifications() {
        Logger.d("NotificationInit", "Initializing notification services...")
        
        // Setup listeners first
        setupTokenHandling()
        setupNotificationClickListener()
        setupPushNotificationListener()
        
        // Check permission status but don't auto-request yet
        viewModelScope.launch {
            kotlinx.coroutines.delay(500) // Wait 500ms for Activity to be ready
            checkInitialPermissionStatus()
        }
    }
    
    /**
     * Check initial permission status without requesting
     */
    private suspend fun checkInitialPermissionStatus() {
        try {
            Logger.d("NotificationInit", "🔍 Checking initial permission status...")
            val hasPermission = notificationService.hasPermission()
            Logger.d("NotificationInit", "📊 Initial permission status: $hasPermission")
            
            if (hasPermission) {
                Logger.d("NotificationInit", "✅ Permission already granted")
                onPermissionGranted()
            } else {
                Logger.d("NotificationInit", "⚠️ Permission not granted")
                Logger.d("NotificationInit", "💡 Call requestPermissionManually() to request permission")
            }
        } catch (e: Exception) {
            Logger.e("NotificationInit", "Error checking permission: ${e.message}")
        }
    }
    
    /**
     * Public function to manually request permission
     * Call this from a button or UI action
     */
    fun requestPermissionManually() {
        requestNotificationPermission()
    }

    /**
     * Request notification permission on app startup
     */
    private fun requestNotificationPermission() {
        viewModelScope.launch {
            try {
                Logger.d("NotificationInit", "🔍 Checking current permission status...")
                val hasPermission = notificationService.hasPermission()
                Logger.d("NotificationInit", "📊 Current permission status: $hasPermission")
                
                if (hasPermission) {
                    Logger.d("NotificationInit", "✅ Notification permission already granted")
                    onPermissionGranted()
                } else {
                    Logger.d("NotificationInit", "⚠️ Permission not granted, requesting now...")
                    Logger.d("NotificationInit", "📱 Showing permission dialog...")
                    
                    val granted = notificationService.requestPermission()
                    
                    Logger.d("NotificationInit", "📊 Permission request result: $granted")
                    
                    if (granted) {
                        Logger.d("NotificationInit", "✅ Notification permission granted!")
                        onPermissionGranted()
                    } else {
                        Logger.d("NotificationInit", "❌ Notification permission denied by user")
                    }
                }
            } catch (e: Exception) {
                Logger.e("NotificationInit", "❌ Error requesting permission: ${e.message}")
                e.printStackTrace()
            }
        }
    }

    /**
     * Called when notification permission is granted
     */
    private fun onPermissionGranted() {
        viewModelScope.launch {
            // Get the initial FCM token
            val token = notificationService.getToken()
            if (token != null) {
                Logger.d("NotificationInit", "📱 FCM Token: $token")
                handleNewToken(token)
            } else {
                Logger.d("NotificationInit", "⚠️ FCM Token not available yet")
            }
        }
    }

    /**
     * Setup FCM token handling
     * Listen for token updates and handle them
     */
    private fun setupTokenHandling() {
        notificationService.onTokenUpdate { token ->
            Logger.d("NotificationInit", "🔄 FCM Token updated: $token")
            viewModelScope.launch {
                handleNewToken(token)
            }
        }
    }

    /**
     * Handle new or updated FCM token
     * Send it to your backend server here
     */
    private fun handleNewToken(token: String) {
        try {
            Logger.d("NotificationInit", "🚀 Handling FCM token: $token")
            
            // TODO: Send token to your backend server
            // Example:
            // backendApi.registerDeviceToken(token)
            
            // For now, just log it
            Logger.d("NotificationInit", "Token ready to be sent to backend")
            
        } catch (e: Exception) {
            Logger.e("NotificationInit", "Error handling FCM token: ${e.message}")
        }
    }

    /**
     * Setup listener for notification clicks
     */
    private fun setupNotificationClickListener() {
        notificationService.onNotificationClicked { data ->
            Logger.d("NotificationInit", "👆 Notification clicked with data: $data")
            
            // Handle deep linking based on notification data
            val action = data.get("action") as? String
            val bookId = (data.get("bookId") as? String)?.toLongOrNull()
            
            Logger.d("NotificationInit", "Action: $action, BookId: $bookId")
            
            // TODO: Implement navigation based on notification data
            // You can emit events or use a navigation manager here
        }
    }

    /**
     * Setup listener for push notifications when app is in foreground
     */
    private fun setupPushNotificationListener() {
        notificationService.onReceivePushNotification { title, body, data ->
            Logger.d("NotificationInit", "🔔 Push notification received:")
            Logger.d("NotificationInit", "   Title: $title")
            Logger.d("NotificationInit", "   Body: $body")
            Logger.d("NotificationInit", "   Data: $data")
            
            // You can show a custom in-app notification here if needed
            // or let the system notification handle it automatically
        }
    }
}

