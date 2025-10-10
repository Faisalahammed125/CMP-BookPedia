package com.faisal.bookpedia.core.util

import platform.Foundation.NSLog

/**
 * iOS implementation of platform-specific logging
 * Uses NSLog for console output
 */
@PublishedApi
internal actual fun logPlatform(
    level: Logger.Level,
    tag: String,
    message: String,
    throwable: Throwable?
) {
    val levelPrefix = when (level) {
        Logger.Level.VERBOSE -> "V"
        Logger.Level.DEBUG -> "D"
        Logger.Level.INFO -> "I"
        Logger.Level.WARNING -> "W"
        Logger.Level.ERROR -> "E"
    }
    
    val logMessage = buildString {
        append("[$levelPrefix/$tag] ")
        append(message)
        
        if (throwable != null) {
            append("\n")
            append("Exception: ${throwable.message}")
            append("\n")
            append(throwable.stackTraceToString())
        }
    }
    
    NSLog(logMessage)
}

