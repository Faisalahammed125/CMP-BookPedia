package com.faisal.bookpedia.core.util

import android.util.Log

/**
 * Android implementation of platform-specific logging
 * Uses Android's Log class
 */
@PublishedApi
internal actual fun logPlatform(
    level: Logger.Level,
    tag: String,
    message: String,
    throwable: Throwable?
) {
    when (level) {
        Logger.Level.VERBOSE -> {
            if (throwable != null) {
                Log.v(tag, message, throwable)
            } else {
                Log.v(tag, message)
            }
        }
        Logger.Level.DEBUG -> {
            if (throwable != null) {
                Log.d(tag, message, throwable)
            } else {
                Log.d(tag, message)
            }
        }
        Logger.Level.INFO -> {
            if (throwable != null) {
                Log.i(tag, message, throwable)
            } else {
                Log.i(tag, message)
            }
        }
        Logger.Level.WARNING -> {
            if (throwable != null) {
                Log.w(tag, message, throwable)
            } else {
                Log.w(tag, message)
            }
        }
        Logger.Level.ERROR -> {
            if (throwable != null) {
                Log.e(tag, message, throwable)
            } else {
                Log.e(tag, message)
            }
        }
    }
}

