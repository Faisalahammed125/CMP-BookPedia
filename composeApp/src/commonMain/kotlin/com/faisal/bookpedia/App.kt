package com.faisal.bookpedia

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import com.faisal.bookpedia.app.NavigationRoot
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    MaterialTheme {
        NavigationRoot()
    }
}