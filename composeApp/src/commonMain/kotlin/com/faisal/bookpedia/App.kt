package com.faisal.bookpedia

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.faisal.bookpedia.app.NavigationRoot
import com.faisal.bookpedia.core.notification.NotificationInitViewModel
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.viewmodel.koinViewModel

@Composable
@Preview
fun App() {
    // Initialize notifications on app startup
    val notificationViewModel = koinViewModel<NotificationInitViewModel>()
    
    // Keep the ViewModel alive throughout the app lifecycle
    LaunchedEffect(Unit) {
        // ViewModel initialization happens automatically in its init block
    }
    
    MaterialTheme {
        NavigationRoot()
    }
}