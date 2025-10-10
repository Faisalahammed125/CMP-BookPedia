# 📝 Core Utilities

## Logger

A cross-platform logging utility for the Bookpedia app that works seamlessly across Android, iOS, Desktop, and Web platforms.

### Features

- ✅ **Cross-Platform** - Works on all Compose Multiplatform targets
- 🎯 **Multiple Log Levels** - Verbose, Debug, Info, Warning, Error
- 🚀 **Lazy Evaluation** - Optional lazy message evaluation for performance
- 🔧 **Configurable** - Enable/disable globally and set minimum log level
- 📱 **Platform-Native** - Uses platform-specific logging (Android Log, iOS NSLog)
- 🎨 **Easy to Use** - Simple, intuitive API

### Basic Usage

```kotlin
import com.faisal.bookpedia.core.util.Logger

class MyViewModel {
    private val TAG = "MyViewModel"
    
    fun loadData() {
        Logger.d(TAG, "Loading data started")
        
        try {
            // Your code
            Logger.i(TAG, "Data loaded successfully")
        } catch (e: Exception) {
            Logger.e(TAG, "Failed to load data", e)
        }
    }
}
```

### Log Levels

#### 1. Verbose (V)
For detailed debugging information. Use sparingly.

```kotlin
Logger.v("NetworkClient", "Request headers: $headers")
```

#### 2. Debug (D)
For debugging information during development.

```kotlin
Logger.d("BookViewModel", "Searching for: $query")
```

#### 3. Info (I)
For general informational messages.

```kotlin
Logger.i("SplashScreen", "Splash screen timeout completed")
```

#### 4. Warning (W)
For potentially harmful situations.

```kotlin
Logger.w("BookRepository", "Cache is stale, refetching data")
```

#### 5. Error (E)
For error events.

```kotlin
Logger.e("NetworkClient", "API call failed", exception)
```

### Advanced Usage

#### Lazy Message Evaluation

For expensive string operations, use lazy evaluation to avoid computation when logging is disabled:

```kotlin
// Message is only computed if DEBUG level is enabled
Logger.d("BookList") {
    "Book list: ${books.joinToString { it.title }}"
}

// With exception
Logger.e("Repository", exception) {
    "Failed to process ${items.size} items"
}
```

#### Creating Log Tags

##### Option 1: Extension Function
```kotlin
class BookViewModel {
    fun loadBooks() {
        Logger.d(logTag(), "Loading books")
        // Outputs: [D/BookViewModel] Loading books
    }
}
```

##### Option 2: Companion Object Constant
```kotlin
class BookRepository {
    companion object {
        private const val TAG = "BookRepository"
    }
    
    fun searchBooks(query: String) {
        Logger.i(TAG, "Searching for: $query")
    }
}
```

##### Option 3: Top-level Constant
```kotlin
private const val TAG = "BookListScreen"

@Composable
fun BookListScreen() {
    LaunchedEffect(Unit) {
        Logger.d(TAG, "Screen opened")
    }
}
```

### Configuration

#### Disable Logging in Production

```kotlin
// In your app initialization (e.g., MainActivity or iOSApp)
fun initializeApp() {
    Logger.isEnabled = BuildConfig.DEBUG // Android
    // or
    Logger.isEnabled = Platform.isDebugBinary // iOS
}
```

#### Set Minimum Log Level

```kotlin
// Only show warnings and errors in staging builds
Logger.minLevel = Logger.Level.WARNING
```

#### Per-Build Configuration

In your build configuration:

```kotlin
// Application.kt or MainActivity.kt
class BookpediaApp : Application() {
    override fun onCreate() {
        super.onCreate()
        configureLogger()
    }
    
    private fun configureLogger() {
        Logger.isEnabled = BuildConfig.DEBUG
        Logger.minLevel = when {
            BuildConfig.DEBUG -> Logger.Level.VERBOSE
            BuildConfig.BUILD_TYPE == "staging" -> Logger.Level.INFO
            else -> Logger.Level.ERROR
        }
    }
}
```

### Platform-Specific Behavior

#### Android
- Uses native `android.util.Log`
- Logs appear in Logcat
- Supports all standard Logcat features (filtering, colors, etc.)

#### iOS
- Uses `NSLog`
- Logs appear in Xcode console
- Formatted with level prefix: `[D/TagName] Message`

#### Desktop
- Falls back to `println()` (implement if needed)

#### Web
- Falls back to `console.log()` (implement if needed)

### Best Practices

#### 1. Use Appropriate Log Levels
```kotlin
// ✅ Good
Logger.d(TAG, "User clicked search button")
Logger.e(TAG, "Network request failed", exception)

// ❌ Avoid
Logger.e(TAG, "User clicked button") // Not an error
Logger.d(TAG, "Fatal error occurred") // Should be ERROR level
```

#### 2. Include Context in Messages
```kotlin
// ✅ Good
Logger.d(TAG, "Loading book with ID: $bookId")
Logger.e(TAG, "Failed to parse JSON from endpoint: $url", exception)

// ❌ Avoid
Logger.d(TAG, "Loading") // Too vague
Logger.e(TAG, "Error") // No context
```

#### 3. Use Lazy Evaluation for Expensive Operations
```kotlin
// ✅ Good - Only computed if logging is enabled
Logger.d(TAG) {
    "Book details: ${book.toDetailedString()}" // Expensive operation
}

// ❌ Avoid - Computed even if logging is disabled
Logger.d(TAG, "Book details: ${book.toDetailedString()}")
```

#### 4. Don't Log Sensitive Information
```kotlin
// ❌ NEVER do this
Logger.d(TAG, "User password: $password")
Logger.d(TAG, "Credit card: $cardNumber")
Logger.d(TAG, "API token: $token")

// ✅ Good
Logger.d(TAG, "User authenticated successfully")
Logger.d(TAG, "Payment processed")
Logger.d(TAG, "API request authorized")
```

#### 5. Clean Up Debug Logs Before Release
```kotlin
// Use lint or code review to catch debug logs
// Consider using custom lint rules to prevent debug logs in release builds
```

### Examples from Bookpedia

#### ViewModel Logging
```kotlin
class BookListViewModel : ViewModel() {
    private val TAG = "BookListViewModel"
    
    fun onAction(action: BookListAction) {
        Logger.d(TAG, "Action received: ${action::class.simpleName}")
        
        when (action) {
            is BookListAction.OnSearchQueryChange -> {
                Logger.v(TAG, "Search query changed: ${action.query}")
                searchBooks(action.query)
            }
            is BookListAction.OnBookClick -> {
                Logger.i(TAG, "Book clicked: ${action.book.title}")
                navigateToDetails(action.book)
            }
        }
    }
    
    private fun searchBooks(query: String) {
        Logger.d(TAG, "Searching books with query: $query")
        
        viewModelScope.launch {
            bookRepository.searchBooks(query)
                .onSuccess { books ->
                    Logger.i(TAG, "Found ${books.size} books")
                }
                .onError { error ->
                    Logger.e(TAG, "Search failed: ${error::class.simpleName}")
                }
        }
    }
}
```

#### Repository Logging
```kotlin
class BookRepositoryImpl : BookRepository {
    companion object {
        private const val TAG = "BookRepository"
    }
    
    override suspend fun searchBooks(query: String): Result<List<Book>, DataError.Remote> {
        Logger.d(TAG, "searchBooks() called with query: $query")
        
        return try {
            val response = remoteDataSource.searchBooks(query)
            Logger.i(TAG) {
                "Successfully fetched ${response.books.size} books"
            }
            Result.Success(response.books.map { it.toBook() })
        } catch (e: Exception) {
            Logger.e(TAG, "Failed to search books", e)
            Result.Error(DataError.Remote.UNKNOWN)
        }
    }
}
```

#### Network Logging
```kotlin
class KtorRemoteBookDataSource {
    private val TAG = "NetworkClient"
    
    suspend fun searchBooks(query: String): SearchBookResponseDto {
        Logger.d(TAG, "GET /search.json?q=$query")
        
        val startTime = System.currentTimeMillis()
        
        return try {
            val response = httpClient.get("/search.json") {
                parameter("q", query)
            }
            
            val duration = System.currentTimeMillis() - startTime
            Logger.i(TAG, "Request completed in ${duration}ms")
            
            response
        } catch (e: Exception) {
            Logger.e(TAG, "Network request failed", e)
            throw e
        }
    }
}
```

### Performance Considerations

1. **Lazy Evaluation** - Use lambda-based logging for expensive operations
2. **Conditional Compilation** - Logger checks `isEnabled` before any processing
3. **Level Filtering** - Only logs at or above `minLevel` are processed
4. **No Overhead in Production** - When disabled, logging has minimal impact

### Future Enhancements

- [ ] Crash reporting integration (Firebase Crashlytics, Sentry)
- [ ] Log file writing for bug reports
- [ ] Network logging interceptor
- [ ] Performance metrics logging
- [ ] Custom log formatters
- [ ] Log buffering and batching

---

**Note**: Always review and remove unnecessary debug logs before releasing to production.

