package com.faisal.bookpedia.splash.presentation

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.faisal.bookpedia.core.util.Logger
import com.faisal.bookpedia.splash.presentation.components.BookLogo
import kotlinx.coroutines.delay

private const val TAG = "SplashScreen"

/**
 * Splash screen that displays when the app starts
 * Features smooth animations including fade-in, scale, and fade-out
 * 
 * @param onTimeout Callback invoked when the splash screen timeout completes
 */
@Composable
fun SplashScreen(onTimeout: () -> Unit) {
    Logger.d(TAG, "SplashScreen composed")
    var startAnimation by remember { mutableStateOf(false) }
    var showContent by remember { mutableStateOf(true) }
    
    // Animate alpha for fade-in/fade-out effect
    val alpha by animateFloatAsState(
        targetValue = if (startAnimation && showContent) 1f else 0f,
        animationSpec = tween(
            durationMillis = 800,
            easing = FastOutSlowInEasing
        ),
        label = "splash_alpha"
    )
    
    // Animate scale for bouncy entrance effect
    val scale by animateFloatAsState(
        targetValue = if (startAnimation && showContent) 1f else 0.3f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "splash_scale"
    )
    
    // Control splash screen lifecycle
    LaunchedEffect(Unit) {
        Logger.i(TAG, "Starting splash screen animations")
        startAnimation = true
        delay(2500) // Display duration: 2.5 seconds
        Logger.d(TAG, "Starting exit animation")
        showContent = false
        delay(400) // Wait for exit animation to complete
        Logger.i(TAG, "Splash screen completed, triggering timeout callback")
        onTimeout()
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.secondaryContainer,
                        MaterialTheme.colorScheme.tertiaryContainer
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .scale(scale)
                .alpha(alpha)
        ) {
            // Logo container with elevation
            Surface(
                modifier = Modifier.size(160.dp),
                color = Color.White.copy(alpha = 0.95f),
                shape = MaterialTheme.shapes.extraLarge,
                shadowElevation = 12.dp
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    BookLogo(
                        modifier = Modifier.size(120.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // App name
            Text(
                text = "Bookpedia",
                style = MaterialTheme.typography.headlineLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 42.sp,
                    letterSpacing = 1.5.sp
                ),
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // App tagline
            Text(
                text = "Discover Your Next Great Read",
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Medium
                ),
                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
            )
        }
    }
}

