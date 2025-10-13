# Navigation Setup

This document describes the navigation implementation in the Bookpedia app using Jetpack Compose Navigation.

## Overview

The app uses **type-safe navigation** with Jetpack Compose Navigation library, supporting both Android and iOS platforms.

## Architecture

### Routes (`app/Route.kt`)

Navigation routes are defined as a sealed interface with serializable data classes:

```kotlin
sealed interface Route {
    @Serializable
    data object BookList : Route
    
    @Serializable
    data class BookDetail(val bookId: String) : Route
}
```

**Benefits:**
- Type-safe navigation arguments
- Compile-time safety
- No string-based route matching
- Automatic argument parsing

### Navigation Setup (`app/Navigation.kt`)

The `NavigationRoot` composable sets up the NavHost with all app screens:

```kotlin
@Composable
fun NavigationRoot(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = Route.BookList
    ) {
        composable<Route.BookList> { /* ... */ }
        composable<Route.BookDetail> { /* ... */ }
    }
}
```

## Screens

### 1. Book List Screen
- **Route:** `Route.BookList`
- **Entry:** App start destination
- **Navigation:** Clicking a book navigates to detail screen

### 2. Book Detail Screen
- **Route:** `Route.BookDetail(bookId: String)`
- **Entry:** From book list, passes book ID as parameter
- **Navigation:** Back button returns to list
- **Transitions:** Slide in/out animations

## Data Passing Strategy

### BookCache
Since navigation only supports primitive types and strings, we use `BookCache` for passing complex objects:

```kotlin
// In BookList - when clicking a book
BookCache.put(book)
navController.navigate(Route.BookDetail(bookId = book.id))

// In BookDetail - retrieve the book
val book = BookCache.get(bookId)
```

**Why this approach?**
- Navigation arguments should be simple (IDs, strings, primitives)
- Complex objects shouldn't be serialized in navigation args
- Fast data access without network calls
- Clean separation of concerns

**Future Enhancement:**
When implementing local database storage, replace BookCache with database queries using the bookId.

## ViewModels with Navigation

### Passing Parameters to ViewModels

The `BookDetailViewModel` receives the `bookId` as a constructor parameter:

```kotlin
@Composable
fun BookDetailScreenRoot(
    bookId: String,
    onBackClick: () -> Unit,
    viewModel: BookDetailViewModel = koinViewModel { parametersOf(bookId) }
) {
    // ...
}
```

Koin configuration in `BookModule`:
```kotlin
viewModelOf(::BookDetailViewModel)
```

The `parametersOf()` function passes the bookId to the ViewModel constructor.

## Animations

The detail screen uses slide animations:

```kotlin
composable<Route.BookDetail>(
    enterTransition = {
        slideInHorizontally { initialOffset -> initialOffset }
    },
    exitTransition = {
        slideOutHorizontally { initialOffset -> initialOffset }
    }
) { /* ... */ }
```

**Customization:**
- Change animation duration: `.slideInHorizontally(animationSpec = tween(300))`
- Add fade: Combine with `fadeIn()` and `fadeOut()`
- Different directions: Use `slideInVertically()` for vertical slides

## Navigation Patterns

### Navigate Forward
```kotlin
navController.navigate(Route.BookDetail(bookId = "12345"))
```

### Navigate Back
```kotlin
navController.navigateUp()
// or
navController.popBackStack()
```

### Navigate with Options
```kotlin
navController.navigate(Route.BookDetail(bookId = "12345")) {
    // Pop up to start destination
    popUpTo(Route.BookList) {
        saveState = true
    }
    // Avoid multiple copies
    launchSingleTop = true
    // Restore state when navigating back
    restoreState = true
}
```

## Adding New Screens

### Step 1: Add Route
```kotlin
sealed interface Route {
    // ... existing routes
    
    @Serializable
    data class NewScreen(val param: String) : Route
}
```

### Step 2: Create Screen Composable
```kotlin
@Composable
fun NewScreenRoot(
    param: String,
    onBackClick: () -> Unit,
    viewModel: NewViewModel = koinViewModel { parametersOf(param) }
) {
    // Screen implementation
}
```

### Step 3: Add to NavHost
```kotlin
composable<Route.NewScreen> { backStackEntry ->
    val route = backStackEntry.toRoute<Route.NewScreen>()
    NewScreenRoot(
        param = route.param,
        onBackClick = { navController.navigateUp() }
    )
}
```

### Step 4: Navigate to It
```kotlin
navController.navigate(Route.NewScreen(param = "value"))
```

### Step 5: Register ViewModel in Koin
```kotlin
viewModelOf(::NewViewModel)
```

## Best Practices

### ✅ Do's
- Use type-safe routes (sealed interface)
- Pass only IDs/primitives through navigation
- Handle back navigation in UI layer
- Use `parametersOf()` for ViewModel parameters
- Cache complex objects separately
- Use animations for better UX

### ❌ Don'ts
- Don't serialize complex objects in routes
- Don't pass ViewModels between screens
- Don't use string-based routes
- Don't skip Koin registration for ViewModels
- Don't store navigation state in ViewModels

## Testing Navigation

### Test Navigation Actions
```kotlin
@Test
fun `clicking book navigates to detail screen`() {
    val navController = TestNavHostController(ApplicationProvider.getApplicationContext())
    
    composeTestRule.setContent {
        NavigationRoot(navController = navController)
    }
    
    // Click on a book
    composeTestRule.onNodeWithText("Book Title").performClick()
    
    // Verify navigation
    val route = navController.currentBackStackEntry?.destination?.route
    assertTrue(route?.contains("BookDetail") == true)
}
```

## Debugging Navigation

### Enable Navigation Logging
Add to your ViewModel or Navigation setup:
```kotlin
navController.addOnDestinationChangedListener { _, destination, arguments ->
    println("Navigated to: ${destination.route}")
    println("With arguments: $arguments")
}
```

### Common Issues

**Issue:** "No definition found for parameter"
- **Solution:** Ensure ViewModel is registered in Koin module
- Check `parametersOf()` matches constructor parameters

**Issue:** "IllegalArgumentException: Navigation destination that matches request..."
- **Solution:** Verify route is registered in NavHost
- Check route class is properly annotated with `@Serializable`

**Issue:** Empty/null data in detail screen
- **Solution:** Ensure `BookCache.put()` is called before navigation
- Verify bookId is correctly passed

## Future Enhancements

1. **Deep Linking**
   - Add deep link support for sharing books
   - Handle external intents

2. **Bottom Navigation**
   - Add bottom navigation bar
   - Multiple top-level destinations

3. **Nested Navigation**
   - Separate navigation graphs per feature
   - Tab-based navigation

4. **State Restoration**
   - Save/restore navigation state
   - Handle process death

5. **Database Integration**
   - Replace BookCache with Room/SQLDelight
   - Fetch books by ID from local database

## Resources

- [Jetpack Compose Navigation](https://developer.android.com/jetpack/compose/navigation)
- [Type-safe Navigation in Compose](https://developer.android.com/guide/navigation/design/type-safety)
- [Navigation with Koin](https://insert-koin.io/docs/reference/koin-compose/compose-navigation/)


