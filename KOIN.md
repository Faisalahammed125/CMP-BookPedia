# Dependency Injection with Koin

This project uses [Koin](https://insert-koin.io/) for dependency injection across Android and iOS platforms.

## Quick Start

### Android Setup
Koin is automatically initialized in `BookApplication.kt`:
```kotlin
class BookApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@BookApplication)
        }
    }
}
```

### iOS Setup
Koin is initialized in `MainViewController.kt`:
```kotlin
fun MainViewController() = ComposeUIViewController {
    initKoin()
    App()
}
```

### Usage in Compose
```kotlin
@Composable
fun App() {
    val viewModel = koinViewModel<BookListViewModel>()
    // Use viewModel...
}
```

---

## Architecture Overview

### Module Structure

```
core/di/
├── KoinInitializer.kt          # Koin initialization with logging
├── Modules.kt                  # Central module list + platform module
├── NetworkModule.kt            # HTTP client & networking
├── Modules.android.kt          # Android-specific (OkHttp engine)
└── Modules.ios.kt              # iOS-specific (Darwin engine)

book/di/
└── BookModule.kt               # Book feature dependencies
```

### Module Details

#### 1. **KoinInitializer.kt** - Entry Point
```kotlin
fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        printLogger(Level.ERROR)  // Enable logging for debugging
        config?.invoke(this)
        modules(appModules())
    }
}
```

#### 2. **Modules.kt** - Single Source of Truth
```kotlin
fun appModules() = listOf(
    platformModule,    // Platform-specific implementations
    networkModule,     // HTTP client
    bookModule         // Book feature
)
```

#### 3. **NetworkModule.kt** - HTTP Client
```kotlin
val networkModule = module {
    single<HttpClient> {
        HttpClientFactory.create(engine = get())
    }
}
```

#### 4. **Platform Modules** - Engine Implementations

**Android** (`Modules.android.kt`):
```kotlin
actual val platformModule: Module = module {
    single<HttpClientEngine> { OkHttp.create() }
}
```

**iOS** (`Modules.ios.kt`):
```kotlin
actual val platformModule: Module = module {
    single<HttpClientEngine> { Darwin.create() }
}
```

#### 5. **BookModule.kt** - Feature Dependencies
```kotlin
val bookModule = module {
    // Data Layer - Singletons
    singleOf(::KtorRemoteBookDataSource).bind<RemoteBookDataSource>()
    singleOf(::BookRepositoryImpl).bind<BookRepository>()
    
    // Presentation Layer - ViewModels
    viewModelOf(::BookListViewModel)
}
```

---

## Dependency Graph

```
BookListViewModel
    └── BookRepository (interface)
            └── BookRepositoryImpl
                    └── RemoteBookDataSource (interface)
                            └── KtorRemoteBookDataSource
                                    └── HttpClient
                                            └── HttpClientEngine
                                                    ├── OkHttp (Android)
                                                    └── Darwin (iOS)
```

---

## Best Practices

### 1. Module Organization
- Group by **feature**, not by layer
- Keep platform-specific code in separate modules
- Use expect/actual pattern for platform dependencies

### 2. Scoping Strategy
- `single` → One instance throughout app lifecycle (repositories, data sources)
- `viewModel` → Scoped to composable lifecycle, auto-cleanup
- `factory` → New instance every time (rarely needed)

### 3. Interface Binding
Always bind implementations to interfaces:
```kotlin
singleOf(::BookRepositoryImpl).bind<BookRepository>()
```
This enables easy mocking for tests and follows dependency inversion principle.

### 4. Logging
Adjust log level based on build variant:
```kotlin
printLogger(Level.ERROR)  // Production
printLogger(Level.DEBUG)  // Development
```

---

## Adding New Features

To add a new feature module:

**1. Create feature module** (`feature/di/FeatureModule.kt`):
```kotlin
val featureModule = module {
    // Data layer
    singleOf(::FeatureRepositoryImpl).bind<FeatureRepository>()
    
    // Presentation layer
    viewModelOf(::FeatureViewModel)
}
```

**2. Add to `appModules()`** in `core/di/Modules.kt`:
```kotlin
fun appModules() = listOf(
    platformModule,
    networkModule,
    bookModule,
    featureModule  // Add here
)
```

That's it! Koin will automatically resolve all dependencies.

---

## Testing

### Unit Testing ViewModels
```kotlin
class BookViewModelTest : KoinTest {
    private lateinit var viewModel: BookListViewModel
    
    @BeforeTest
    fun setup() {
        startKoin {
            modules(mockBookModule)  // Use mock module
        }
        viewModel = get()
    }
    
    @AfterTest
    fun teardown() {
        stopKoin()
    }
    
    @Test
    fun `test search books`() {
        // Test your ViewModel
    }
}
```

### Module Verification
Add tests to verify module configuration:
```kotlin
@OptIn(KoinExperimentalAPI::class)
@Test
fun `verify bookModule configuration`() {
    bookModule.verify()  // Ensures all dependencies are resolvable
}
```

---

## Troubleshooting

### ❌ "No definition found for type 'X'"
- Ensure the module is added to `appModules()` in `Modules.kt`
- Verify the dependency is defined with `single`, `factory`, or `viewModel`
- Check that interfaces are bound using `.bind<Interface>()`

### ❌ "Multiple definitions found"
- Look for duplicate module definitions
- Ensure each type is defined only once
- Use named qualifiers if you need multiple instances: `single(named("api1")) { ... }`

### ❌ Platform-specific crash
- Verify platform module is properly implemented (check `Modules.android.kt` or `Modules.ios.kt`)
- Ensure `initKoin()` is called on app startup

---

## Recommended Improvements

### 1. Module Verification Tests (High Priority)
Add tests to catch DI errors in CI/CD:
```kotlin
@Test
fun `verify all modules load correctly`() {
    appModules().forEach { module ->
        module.verify()
    }
}
```

### 2. Build-Variant Logging (Medium Priority)
Use different log levels for debug/release builds:
```kotlin
printLogger(if (BuildConfig.DEBUG) Level.DEBUG else Level.ERROR)
```

### 3. Separate ViewModel Module (As Needed)
As the app grows, consider separating ViewModels:
```kotlin
val bookDataModule = module { /* data layer */ }
val bookPresentationModule = module { /* ViewModels */ }
```

### 4. Named Qualifiers (When Needed)
For multiple instances of the same type:
```kotlin
single(named("mainApi")) { HttpClient(...) }
single(named("analyticsApi")) { HttpClient(...) }
```

---

## Resources

- [Koin Documentation](https://insert-koin.io/)
- [Koin for Compose Multiplatform](https://insert-koin.io/docs/reference/koin-compose/multiplatform/)
- [Koin Testing](https://insert-koin.io/docs/reference/koin-test/testing)

