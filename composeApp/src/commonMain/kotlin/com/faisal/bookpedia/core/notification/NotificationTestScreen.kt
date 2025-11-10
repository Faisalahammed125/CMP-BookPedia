package com.faisal.bookpedia.core.notification

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import org.koin.compose.viewmodel.koinViewModel
import org.koin.compose.koinInject

/**
 * Test screen to manually request notification permission
 * Add this to your navigation to test notifications
 */
@Composable
fun NotificationTestScreen(
    onContinueToApp: () -> Unit = {}
) {
    val notificationViewModel: NotificationInitViewModel = koinViewModel()
    val notificationService: NotificationService = koinInject()
    val scope = rememberCoroutineScope()
    
    var statusMessage by remember { mutableStateOf("Ready to test") }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Text(
            text = "Notification Test",
            style = MaterialTheme.typography.headlineMedium
        )
        
        Text(
            text = statusMessage,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Request Permission Button
        Button(
            onClick = {
                scope.launch {
                    statusMessage = "Requesting permission..."
                    notificationViewModel.requestPermissionManually()
                    
                    // Check result after a delay
                    kotlinx.coroutines.delay(2000)
                    val hasPermission = notificationService.hasPermission()
                    statusMessage = if (hasPermission) {
                        "✅ Permission granted!"
                    } else {
                        "❌ Permission denied"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Request Notification Permission")
        }
        
        // Check Permission Status Button
        Button(
            onClick = {
                scope.launch {
                    val hasPermission = notificationService.hasPermission()
                    statusMessage = if (hasPermission) {
                        "✅ Permission is granted"
                    } else {
                        "⚠️ Permission is NOT granted"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Check Permission Status")
        }
        
        // Get FCM Token Button
        Button(
            onClick = {
                scope.launch {
                    statusMessage = "Getting FCM token..."
                    val token = notificationService.getToken()
                    statusMessage = if (token != null) {
                        "Token: ${token.take(50)}..."
                    } else {
                        "⚠️ No token available"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Get FCM Token")
        }
        
        // Send Test Notification Button
        Button(
            onClick = {
                scope.launch {
                    val hasPermission = notificationService.hasPermission()
                    if (hasPermission) {
                        notificationService.sendLocalNotification(
                            title = "Test Notification 🎉",
                            body = "This is a test notification!"
                        )
                        statusMessage = "✅ Notification sent!"
                    } else {
                        statusMessage = "❌ Permission needed to send notification"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Send Test Notification")
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Continue to App Button
        Button(
            onClick = onContinueToApp,
            modifier = Modifier.fillMaxWidth(),
            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary
            )
        ) {
            Text("Continue to App")
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Check Logcat for detailed logs",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

