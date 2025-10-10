package com.faisal.bookpedia.splash.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Custom book logo with 3D appearance using Surface components
 * Features shadow elevations and rotation for a dynamic, premium look
 */
@Composable
fun BookLogo(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.Bottom
        ) {
            // First book - slightly tilted left
            Surface(
                modifier = Modifier
                    .size(width = 28.dp, height = 70.dp)
                    .offset(y = 4.dp)
                    .rotate(-8f),
                color = Color(0xFF6366F1), // Indigo
                shape = RoundedCornerShape(4.dp),
                shadowElevation = 4.dp
            ) {
                Box(modifier = Modifier.padding(6.dp)) {
                    Surface(
                        modifier = Modifier
                            .width(16.dp)
                            .height(4.dp),
                        color = Color.White.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(2.dp)
                    ) {}
                }
            }
            
            // Second book - taller, centered
            Surface(
                modifier = Modifier
                    .size(width = 30.dp, height = 80.dp),
                color = Color(0xFFEC4899), // Pink
                shape = RoundedCornerShape(4.dp),
                shadowElevation = 6.dp
            ) {
                Column(
                    modifier = Modifier.padding(6.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Surface(
                        modifier = Modifier
                            .width(18.dp)
                            .height(4.dp),
                        color = Color.White.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(2.dp)
                    ) {}
                    Surface(
                        modifier = Modifier
                            .width(14.dp)
                            .height(4.dp),
                        color = Color.White.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(2.dp)
                    ) {}
                }
            }
            
            // Third book - tilted right
            Surface(
                modifier = Modifier
                    .size(width = 28.dp, height = 75.dp)
                    .offset(y = 2.dp)
                    .rotate(8f),
                color = Color(0xFF10B981), // Green
                shape = RoundedCornerShape(4.dp),
                shadowElevation = 4.dp
            ) {
                Box(modifier = Modifier.padding(6.dp)) {
                    Surface(
                        modifier = Modifier
                            .width(16.dp)
                            .height(4.dp),
                        color = Color.White.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(2.dp)
                    ) {}
                }
            }
            
            // Fourth book - slightly shorter
            Surface(
                modifier = Modifier
                    .size(width = 28.dp, height = 68.dp)
                    .offset(y = 5.dp)
                    .rotate(-5f),
                color = Color(0xFFF59E0B), // Amber
                shape = RoundedCornerShape(4.dp),
                shadowElevation = 4.dp
            ) {
                Box(modifier = Modifier.padding(6.dp)) {
                    Surface(
                        modifier = Modifier
                            .width(16.dp)
                            .height(4.dp),
                        color = Color.White.copy(alpha = 0.3f),
                        shape = RoundedCornerShape(2.dp)
                    ) {}
                }
            }
        }
        
        // Star accent on top of center book
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = null,
            modifier = Modifier
                .size(24.dp)
                .offset(y = (-50).dp),
            tint = Color(0xFFFBBF24) // Yellow star
        )
    }
}

