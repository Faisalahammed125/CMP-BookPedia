package com.faisal.bookpedia.core.util

/**
 * Cross-platform logging utility for Bookpedia app
 * 
 * Usage:
 * ```
 * Logger.d("MyTag", "Debug message")
 * Logger.e("MyTag", "Error message", exception)
 * Logger.i("MyTag") { "Lazy evaluated message" }
 * ```
 */
object Logger {
    
    /**
     * Controls whether logging is enabled globally
     * Set to false in production builds
     */
    var isEnabled: Boolean = true
    
    /**
     * Log level enumeration
     */
    enum class Level {
        VERBOSE,
        DEBUG,
        INFO,
        WARNING,
        ERROR
    }
    
    /**
     * Minimum log level to display
     * Logs below this level will be ignored
     */
    var minLevel: Level = Level.VERBOSE
    
    /**
     * Verbose log - detailed information for debugging
     */
    fun v(tag: String, message: String, throwable: Throwable? = null) {
        if (shouldLog(Level.VERBOSE)) {
            logPlatform(Level.VERBOSE, tag, message, throwable)
        }
    }
    
    /**
     * Verbose log with lazy message evaluation
     */
    inline fun v(tag: String, throwable: Throwable? = null, message: () -> String) {
        if (shouldLog(Level.VERBOSE)) {
            logPlatform(Level.VERBOSE, tag, message(), throwable)
        }
    }
    
    /**
     * Debug log - information useful for debugging
     */
    fun d(tag: String, message: String, throwable: Throwable? = null) {
        if (shouldLog(Level.DEBUG)) {
            logPlatform(Level.DEBUG, tag, message, throwable)
        }
    }
    
    /**
     * Debug log with lazy message evaluation
     */
    inline fun d(tag: String, throwable: Throwable? = null, message: () -> String) {
        if (shouldLog(Level.DEBUG)) {
            logPlatform(Level.DEBUG, tag, message(), throwable)
        }
    }
    
    /**
     * Info log - general informational messages
     */
    fun i(tag: String, message: String, throwable: Throwable? = null) {
        if (shouldLog(Level.INFO)) {
            logPlatform(Level.INFO, tag, message, throwable)
        }
    }
    
    /**
     * Info log with lazy message evaluation
     */
    inline fun i(tag: String, throwable: Throwable? = null, message: () -> String) {
        if (shouldLog(Level.INFO)) {
            logPlatform(Level.INFO, tag, message(), throwable)
        }
    }
    
    /**
     * Warning log - potentially harmful situations
     */
    fun w(tag: String, message: String, throwable: Throwable? = null) {
        if (shouldLog(Level.WARNING)) {
            logPlatform(Level.WARNING, tag, message, throwable)
        }
    }
    
    /**
     * Warning log with lazy message evaluation
     */
    inline fun w(tag: String, throwable: Throwable? = null, message: () -> String) {
        if (shouldLog(Level.WARNING)) {
            logPlatform(Level.WARNING, tag, message(), throwable)
        }
    }
    
    /**
     * Error log - error events
     */
    fun e(tag: String, message: String, throwable: Throwable? = null) {
        if (shouldLog(Level.ERROR)) {
            logPlatform(Level.ERROR, tag, message, throwable)
        }
    }
    
    /**
     * Error log with lazy message evaluation
     */
    inline fun e(tag: String, throwable: Throwable? = null, message: () -> String) {
        if (shouldLog(Level.ERROR)) {
            logPlatform(Level.ERROR, tag, message(), throwable)
        }
    }
    
    /**
     * Check if a log level should be logged
     * Internal with @PublishedApi to allow access from inline functions
     */
    @PublishedApi
    internal fun shouldLog(level: Level): Boolean {
        return isEnabled && level.ordinal >= minLevel.ordinal
    }
}

/**
 * Platform-specific logging implementation
 * This function is expected to be implemented in each platform's source set
 * 
 * Note: Marked with @PublishedApi to allow access from public inline functions.
 * This is not intended for direct use outside of the Logger object.
 */
@PublishedApi
internal expect fun logPlatform(
    level: Logger.Level,
    tag: String,
    message: String,
    throwable: Throwable?
)

/**
 * Extension function to create a tag from a class
 * Usage: Logger.d(TAG, "message")
 */
inline fun <reified T> T.logTag(): String = T::class.simpleName ?: "Unknown"

/**
 * Constant for creating log tags
 * Usage: private const val TAG = "MyClass"
 */
const val TAG = "Bookpedia"

