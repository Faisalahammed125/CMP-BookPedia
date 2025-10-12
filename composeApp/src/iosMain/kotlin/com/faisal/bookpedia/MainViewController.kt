package com.faisal.bookpedia

import androidx.compose.ui.window.ComposeUIViewController
import com.faisal.bookpedia.core.di.initKoin

fun MainViewController() = ComposeUIViewController {
    initKoin()
    App()
}