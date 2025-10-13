# CMP Bookpedia

A Kotlin Multiplatform book search application targeting Android and iOS, built with Compose Multiplatform.

## Project Structure

* **[/composeApp](./composeApp/src)** - Shared code across platforms
  - **[commonMain](./composeApp/src/commonMain/kotlin)** - Common Kotlin code for all platforms
    - `book/` - Book search feature (data, domain, presentation layers)
    - `core/` - Core utilities, networking, and DI setup
    - `splash/` - Splash screen
  - **[androidMain](./composeApp/src/androidMain/kotlin)** - Android-specific implementations
  - **[iosMain](./composeApp/src/iosMain/kotlin)** - iOS-specific implementations

* **[/iosApp](./iosApp/iosApp)** - iOS application entry point and SwiftUI code

## Architecture

The project follows **Clean Architecture** principles with clear separation of concerns:

- **Presentation Layer**: Compose UI + ViewModels
- **Domain Layer**: Business logic and repository interfaces
- **Data Layer**: Network data sources and repository implementations

### Key Technologies

- **Compose Multiplatform** - Shared UI across platforms
- **Ktor** - HTTP client with platform-specific engines (OkHttp/Darwin)
- **Koin** - Dependency injection
- **Coroutines & Flow** - Async operations and reactive state
- **kotlinx.serialization** - JSON serialization

## Features

- 📚 Book search using OpenLibrary API
- 🔍 Real-time search with debouncing
- 🎨 Modern Material Design 3 UI
- 🌐 Shared business logic across platforms
- 💉 Dependency injection with Koin

## Documentation

### Dependency Injection
This project uses Koin for dependency injection. See [KOIN.md](./KOIN.md) for complete documentation including:
- Quick start guide
- Module architecture
- Best practices
- Testing strategies
- Troubleshooting

### Navigation
The app uses type-safe Jetpack Compose Navigation. See [NAVIGATION.md](./NAVIGATION.md) for details on:
- Route definitions
- Screen navigation
- Data passing strategies
- Adding new screens
- Best practices

### Build and Run Android Application

To build and run the development version of the Android app, use the run configuration from the run widget
in your IDE’s toolbar or build it directly from the terminal:
- on macOS/Linux
  ```shell
  ./gradlew :composeApp:assembleDebug
  ```
- on Windows
  ```shell
  .\gradlew.bat :composeApp:assembleDebug
  ```

### Build and Run iOS Application

To build and run the development version of the iOS app, use the run configuration from the run widget
in your IDE’s toolbar or open the [/iosApp](./iosApp) directory in Xcode and run it from there.

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…