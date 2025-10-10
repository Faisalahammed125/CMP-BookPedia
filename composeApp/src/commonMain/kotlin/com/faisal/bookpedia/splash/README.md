# 🎨 Splash Feature

## Overview
The Splash feature provides a beautiful, animated splash screen that appears when the application launches. It creates a smooth first impression with elegant animations and professional design.

## Architecture

```
splash/
└── presentation/
    ├── SplashScreen.kt           # Main splash screen composable
    └── components/
        └── BookLogo.kt            # Custom animated book logo
```

## Components

### SplashScreen
The main composable that orchestrates the splash screen experience.

**Features:**
- ✨ Smooth fade-in/fade-out animations
- 🎯 Spring-based scale animation with bounce effect
- 🎨 Gradient background using Material3 theme colors
- ⏱️ Configurable display duration (default: 2.5 seconds)
- 📱 Responsive design that adapts to all screen sizes

**Usage:**
```kotlin
SplashScreen(
    onTimeout = {
        // Navigate to main content
    }
)
```

### BookLogo
A custom-designed logo component featuring four colorful books with a star accent, built with Compose `Surface` components for a premium 3D appearance.

**Features:**
- 📚 Four distinct books with unique colors (Indigo, Pink, Green, Amber)
- ⭐ Golden star accent positioned above books
- 🎭 Subtle rotation and offset for dynamic appearance
- 🔲 Configurable size through modifier
- 💎 **Shadow elevations** for realistic 3D depth
- 🎨 **Rounded corners** for modern, polished look
- ✨ **Premium appearance** with proper lighting and shadows

**Books:**
1. **Indigo Book** - Tilted -8°, slightly shorter, 4dp elevation
2. **Pink Book** - Center, tallest, with page details, 6dp elevation
3. **Green Book** - Tilted +8°, medium height, 4dp elevation
4. **Amber Book** - Tilted -5°, shorter, 4dp elevation

**Implementation:**
The logo uses Material3 `Surface` components with shadow elevations to create depth. Each book is individually rotated and offset for a dynamic, bookshelf-like appearance. White semi-transparent lines represent pages for added detail.

**Why Surface over ImageVector?**
While `ImageVector` would be more performant, we chose `Surface` components for superior visual quality:
- ✅ Real shadows and elevations create depth
- ✅ Material Design lighting effects
- ✅ More premium and polished appearance
- ✅ Better visual hierarchy with varying elevations
- ⚠️ For a splash screen (shown for 2.5s), visual quality > micro-optimizations

**Usage:**
```kotlin
BookLogo(
    modifier = Modifier.size(120.dp)
)
```

## Animation Details

### Timing Sequence
1. **0ms** - Splash screen appears (alpha: 0, scale: 0.3)
2. **0-800ms** - Fade-in and scale-up animation
3. **2500ms** - Start exit animation
4. **2500-2900ms** - Fade-out and scale-down
5. **2900ms** - Trigger onTimeout callback

### Animation Specifications
- **Alpha Animation**
  - Type: Tween
  - Duration: 800ms
  - Easing: FastOutSlowInEasing
  
- **Scale Animation**
  - Type: Spring
  - Damping Ratio: MediumBouncy
  - Stiffness: Low

## Customization

### Adjust Display Duration
```kotlin
// In SplashScreen.kt
LaunchedEffect(Unit) {
    startAnimation = true
    delay(3000) // Change from 2500 to 3000ms
    showContent = false
    delay(400)
    onTimeout()
}
```

### Change Colors
```kotlin
// Modify book colors in BookLogo.kt
color = Color(0xFF6366F1) // Change to your brand color
```

### Adjust Animation Speed
```kotlin
// Change animation duration
animationSpec = tween(
    durationMillis = 1000, // Faster: 600, Slower: 1200
    easing = FastOutSlowInEasing
)
```

### Modify Spring Effect
```kotlin
// Adjust bounce intensity
animationSpec = spring(
    dampingRatio = Spring.DampingRatioLowBouncy, // More bouncy
    stiffness = Spring.StiffnessMedium // Faster spring
)
```

## Integration

The splash screen is integrated at the app level in `App.kt`:

```kotlin
@Composable
fun App(engine: HttpClientEngine) {
    var showSplash by remember { mutableStateOf(true) }
    MaterialTheme {
        if (showSplash) {
            SplashScreen { showSplash = false }
        } else {
            // Main app content
        }
    }
}
```

## Design Decisions

### Why This Structure?
1. **Separation of Concerns**: Logo is a separate component for reusability
2. **Clean Architecture**: Follows the project's feature-based structure
3. **Maintainability**: Easy to modify or replace components independently
4. **Testability**: Components can be tested in isolation

### Material3 Integration
- Uses `MaterialTheme.colorScheme` for gradient background
- Respects system theme colors
- Uses Material3 typography and shapes
- Follows Material Design animation principles

### Performance Considerations
- Lightweight components with minimal recomposition
- Efficient animation using `animateFloatAsState`
- No external image assets - pure code-based design
- Smooth 60fps animations on all platforms

## Platform Support
✅ **Android** - Full support with native splash screen integration  
✅ **iOS** - Full support with launch screen storyboard  
✅ **Desktop** - Full support (JVM/Native)  
✅ **Web** - Full support (Wasm/JS)

## Future Enhancements
- [ ] Add different logo variants for different app states
- [ ] Implement progress indicator for long loading times
- [ ] Add haptic feedback on iOS
- [ ] Support for dark/light theme variations
- [ ] Lottie animation integration option

## Related Files
- **Native Android**: `androidMain/res/drawable/splash_icon.xml` (Source for BookLogo)
- **Native Android**: `androidMain/res/values/themes.xml`
- **Native iOS**: `iosApp/iosApp/LaunchScreen.storyboard`
- **Main App**: `App.kt`

## Architecture Decision: Visual Quality First

**Why separate implementations for native and Compose?**

We maintain two logo implementations:
- **`splash_icon.xml`**: Flat vector for native Android splash (fast, instant display)
- **`BookLogo.kt`**: Rich Surface components for Compose splash (beautiful, with depth)

**Design Philosophy:**
1. **Native Splash**: Speed and instant display are priority → Use flat XML vector
2. **Compose Splash**: Visual quality and brand impression are priority → Use 3D Surface components

**Visual Quality vs Performance:**
We chose `Surface` components over `ImageVector` for the Compose logo because:
- ✨ **Shadow elevations** create realistic depth
- 🎨 **Material Design lighting** adds premium feel  
- 💎 **3D appearance** makes better first impression
- ⏱️ **Splash duration is short** (2.5s) - micro-optimizations not critical
- 🎯 **Brand perception matters** - this is the first thing users see

**The Flow:**
```
Design → splash_icon.xml → Native Android Splash (flat, instant)
      ↘
        BookLogo.kt → Compose Splash (3D, beautiful)
```

**Trade-off Accepted:**
Slightly more rendering work for significantly better visual appeal. For a splash screen that appears once per app launch and lasts 2.5 seconds, this is the right choice.

---

**Note**: This feature works in conjunction with native splash screens on Android and iOS for the best user experience.

