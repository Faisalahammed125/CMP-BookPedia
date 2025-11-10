package com.faisal.bookpedia.core.notification

import com.mmk.kmpnotifier.notification.NotifierManager
import com.mmk.kmpnotifier.notification.PayloadData
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

class NotificationService {
    private val notifierManager = NotifierManager
    private val permissionUtil = notifierManager.getPermissionUtil()

    // Check if notification permission is granted
    suspend fun hasPermission(): Boolean = suspendCancellableCoroutine { continuation ->
        permissionUtil.hasNotificationPermission { isGranted ->
            continuation.resumeWith(Result.success(isGranted))
        }
    }

    // Request notification permission
    suspend fun requestPermission(): Boolean = suspendCancellableCoroutine { continuation ->
        permissionUtil.askNotificationPermission { isGranted ->
            continuation.resumeWith(Result.success(isGranted))
        }
    }

    // Check and request permission if needed
    suspend fun ensurePermission(): Boolean {
        return if (hasPermission()) {
            true
        } else {
            requestPermission()
        }
    }

    // Get FCM token
    suspend fun getToken(): String? {
        return notifierManager.getPushNotifier().getToken()
    }

    // Listen for token updates
    fun onTokenUpdate(callback: (String) -> Unit) {
        NotifierManager.addListener(object : NotifierManager.Listener {
            override fun onNewToken(token: String) {
                println("New FCM Token: $token")
                callback(token)
            }
        })
    }

    // Listen for push notifications (when app is in foreground)
    fun onReceivePushNotification(
        onNotification: (title: String?, body: String?, data: PayloadData) -> Unit
    ) {
        NotifierManager.addListener(object : NotifierManager.Listener {
            override fun onPushNotificationWithPayloadData(
                title: String?,
                body: String?,
                data: PayloadData
            ) {
                println("Push Notification received - Title: $title, Body: $body")
                onNotification(title, body, data)
            }
        })
    }

    // Listen for notification taps (when user clicks on notification)
    fun onNotificationClicked(callback: (PayloadData) -> Unit) {
        NotifierManager.addListener(object : NotifierManager.Listener {
            override fun onNotificationClicked(data: PayloadData) {
                println("Notification clicked with data: $data")
                callback(data)
            }
        })
    }

    // Send local notification (optional)
    fun sendLocalNotification(title: String, body: String) {
        notifierManager.getLocalNotifier().notify(
            title = title,
            body = body
        )
    }
}