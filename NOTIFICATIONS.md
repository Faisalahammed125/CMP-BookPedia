# 📱 Notifications Guide - Complete Reference

## Quick Start

Your notification system is **fully integrated and working**! When your app starts, it automatically:
- ✅ Requests notification permission
- ✅ Gets FCM token
- ✅ Listens for token updates
- ✅ Handles notification clicks
- ✅ Listens for push notifications

**Just run your app and it works!**

---

## Table of Contents

1. [How It Works](#how-it-works)
2. [Testing](#testing)
3. [Customization](#customization)
4. [Usage Examples](#usage-examples)
5. [Troubleshooting](#troubleshooting)
6. [File Structure](#file-structure)

---

## How It Works

### Automatic Initialization

When your app starts:
```
App.kt
  ↓
Creates NotificationInitViewModel (via Koin)
  ↓
ViewModel.init() runs automatically
  ↓
┌─────────────────────────────────┐
│ 1. Requests Permission          │
│ 2. Gets FCM Token               │
│ 3. Sets up Listeners            │
└─────────────────────────────────┘
```

### Where to See Logs

**Android (Logcat):**
```bash
# Filter by: NotificationInit
```

**iOS (Xcode Console):**
```bash
# Filter by: NotificationInit
```

**Expected Output:**
```
[NotificationInit] Initializing notification services...
[NotificationInit] ⚠️ Requesting notification permission...
[NotificationInit] ✅ Notification permission granted!
[NotificationInit] 📱 FCM Token: eyJhbGciOiJSUzI1NiIsInR5cCI...
[NotificationInit] 🚀 Handling FCM token
[NotificationInit] Token ready to be sent to backend
```

---

## Testing

### Test 1: Permission & Token
1. Run your app
2. Grant permission when prompted
3. Check logs for FCM token
4. Copy the token - you'll need it for testing!

### Test 2: Send Push Notification
1. Copy FCM token from logs
2. Go to [Firebase Console](https://console.firebase.google.com/) → Cloud Messaging
3. Click "Send your first message"
4. Enter title and body
5. Click "Send test message" → Paste your token → Send
6. Notification should appear!

### Test 3: Local Notification
Add this button anywhere to test:
```kotlin
@Composable
fun TestNotificationButton() {
    val notificationService: NotificationService = koinInject()
    val scope = rememberCoroutineScope()
    
    Button(onClick = {
        scope.launch {
            notificationService.sendLocalNotification(
                title = "Test Notification 🎉",
                body = "It works!"
            )
        }
    }) {
        Text("Send Test Notification")
    }
}
```

---

## Customization

### 1. Send Token to Your Backend

**File:** `NotificationInitViewModel.kt`  
**Function:** `handleNewToken(token: String)`

```kotlin
private suspend fun handleNewToken(token: String) {
    try {
        Logger.d("NotificationInit", "🚀 Sending FCM token to backend...")
        
        // ⭐ ADD YOUR API CALL HERE
        val response = backendApi.registerDeviceToken(
            token = token,
            platform = if (Platform.isAndroid) "android" else "ios",
            appVersion = BuildKonfig.VERSION_NAME
        )
        
        if (response.isSuccess) {
            Logger.d("NotificationInit", "✅ Token registered successfully")
        }
        
    } catch (e: Exception) {
        Logger.e("NotificationInit", "Error: ${e.message}")
    }
}
```

### 2. Handle Notification Clicks

**File:** `NotificationInitViewModel.kt`  
**Function:** `setupNotificationClickListener()`

```kotlin
private fun setupNotificationClickListener() {
    notificationService.onNotificationClicked { data ->
        Logger.d("NotificationInit", "👆 Notification clicked")
        
        val action = data.get("action") as? String
        
        // ⭐ ADD YOUR NAVIGATION HERE
        when (action) {
            "open_book" -> {
                val bookId = (data.get("bookId") as? String)?.toLongOrNull()
                bookId?.let { 
                    // Navigate to book detail
                    navigationManager.navigateToBookDetail(it)
                }
            }
            "open_favorites" -> {
                // Navigate to favorites
                navigationManager.navigateToFavorites()
            }
        }
    }
}
```

### 3. Handle Foreground Push Notifications

**File:** `NotificationInitViewModel.kt`  
**Function:** `setupPushNotificationListener()`

```kotlin
private fun setupPushNotificationListener() {
    notificationService.onReceivePushNotification { title, body, data ->
        Logger.d("NotificationInit", "🔔 Push notification received:")
        Logger.d("NotificationInit", "   Title: $title")
        Logger.d("NotificationInit", "   Body: $body")
        
        // ⭐ OPTIONAL: Show custom in-app notification
        showCustomInAppNotification(title, body)
    }
}
```

### 4. Delay Permission Request

Don't want to request permission immediately?

**Edit:** `NotificationInitViewModel.kt` → `initializeNotifications()`

```kotlin
private fun initializeNotifications() {
    Logger.d("NotificationInit", "Initializing notification services...")
    
    // Setup listeners first
    setupTokenHandling()
    setupNotificationClickListener()
    setupPushNotificationListener()
    
    // Comment this out to disable auto-request
    // requestNotificationPermission()  ❌
}

// Add public function to request later
fun requestPermissionManually() {
    requestNotificationPermission()
}
```

Then call manually when needed:
```kotlin
val viewModel: NotificationInitViewModel = koinViewModel()
Button(onClick = { viewModel.requestPermissionManually() }) {
    Text("Enable Notifications")
}
```

---

## Usage Examples

### Send Local Notification (Any ViewModel)

```kotlin
class MyViewModel(
    private val notificationService: NotificationService
) : ViewModel() {
    
    fun sendNotification() {
        viewModelScope.launch {
            notificationService.sendLocalNotification(
                title = "Hello",
                body = "This is a notification!"
            )
        }
    }
}
```

### Send Local Notification (Composable)

```kotlin
@Composable
fun MyScreen() {
    val notificationService: NotificationService = koinInject()
    val scope = rememberCoroutineScope()
    
    Button(onClick = {
        scope.launch {
            notificationService.sendLocalNotification(
                title = "Button Clicked",
                body = "You clicked the button!"
            )
        }
    }) {
        Text("Send Notification")
    }
}
```

### Check Permission Status

```kotlin
val notificationService: NotificationService = koinInject()
viewModelScope.launch {
    val hasPermission = notificationService.hasPermission()
    if (hasPermission) {
        println("✅ Can send notifications")
    } else {
        println("❌ Need to request permission")
    }
}
```

### Request Permission Manually

```kotlin
val notificationService: NotificationService = koinInject()
viewModelScope.launch {
    val granted = notificationService.ensurePermission()
    if (granted) {
        println("✅ Permission granted")
    }
}
```

### Get Current FCM Token

```kotlin
val notificationService: NotificationService = koinInject()
viewModelScope.launch {
    val token = notificationService.getToken()
    println("FCM Token: $token")
}
```

### Listen for Token Updates

```kotlin
notificationService.onTokenUpdate { token ->
    println("New token: $token")
    // Send to backend
}
```

---

## Notification Payload Format

When sending push notifications from your backend or Firebase Console:

```json
{
  "notification": {
    "title": "Check out this book!",
    "body": "Harry Potter is now available"
  },
  "data": {
    "action": "open_book",
    "bookId": "12345"
  }
}
```

**Data Fields:**
- `action` - What to do when clicked (e.g., "open_book", "open_favorites")
- `bookId` - Additional data for navigation
- Add any custom fields you need!

---

## Troubleshooting

### ❌ No Permission Dialog

**Problem:** Permission dialog doesn't appear

**Solutions:**
1. Check logs for errors
2. Verify `NotificationModule` is in `appModules()`
3. Check if permission already granted in system settings
4. Uninstall and reinstall app

### ❌ No FCM Token

**Problem:** Token is `null` or not received

**Solutions:**

**Android:**
- Check `google-services.json` is in `composeApp/` folder
- Verify Firebase project is configured correctly
- Ensure internet connection
- Check device has Google Play Services

**iOS:**
- FCM tokens **only work on physical devices** (not simulator)
- Verify APNs certificates in Firebase Console
- Check provisioning profile
- Ensure internet connection

### ❌ Notifications Not Showing

**Problem:** Push notifications don't display

**Solutions:**
1. Verify permission is granted
2. Check notification settings in system settings
3. For Android: Check notification channels aren't blocked
4. Ensure app is in background (foreground notifications need custom handling)
5. Verify Firebase Cloud Messaging is configured

### ❌ Can't Inject NotificationService

**Problem:** Koin can't find NotificationService

**Solutions:**
1. Make sure `NotificationModule` is registered in `Modules.kt`
2. Check that `notificationModule` is in `appModules()` list
3. Rebuild project

### ❌ Token Not Updating

**Problem:** `onTokenUpdate` callback never fires

**Note:** Token updates are rare. They happen when:
- App is reinstalled
- User clears app data
- Device restores from backup
- Token expires (very rare)

**To test:** Uninstall and reinstall the app

---

## File Structure

```
📁 CMP-bookpedia/
├── 📄 NOTIFICATIONS.md                      ← You are here!
│
└── composeApp/src/
    ├── commonMain/kotlin/.../
    │   ├── App.kt                          ← Initializes notifications
    │   │
    │   ├── core/
    │   │   ├── notification/
    │   │   │   ├── NotificationService.kt          ← Main API
    │   │   │   ├── NotificationInitViewModel.kt    ← Startup logic ⭐
    │   │   │   └── NotificationHelper.kt           ← Helper utilities
    │   │   │
    │   │   └── di/
    │   │       ├── NotificationModule.kt           ← Koin DI
    │   │       └── Modules.kt                      ← Registered here
    │   │
    │   └── book/presentation/book_detail/
    │       └── BookDetailViewModel.kt      ← Example usage
    │
    ├── androidMain/kotlin/.../
    │   ├── BookApplication.kt              ← Android init
    │   └── AndroidManifest.xml             ← POST_NOTIFICATIONS permission
    │
    └── iosMain/kotlin/.../
        └── MainViewController.kt           ← iOS init
```

---

## Key Files & What They Do

### 1. NotificationService.kt
**What:** Core notification API  
**Location:** `core/notification/NotificationService.kt`  
**Purpose:** Provides all notification functions (send, check permission, get token, etc.)

### 2. NotificationInitViewModel.kt ⭐
**What:** Handles automatic initialization  
**Location:** `core/notification/NotificationInitViewModel.kt`  
**Purpose:** Automatically requests permission, gets token, sets up listeners on app start  
**Customize here:** Send token to backend, handle navigation

### 3. NotificationModule.kt
**What:** Koin DI module  
**Location:** `core/di/NotificationModule.kt`  
**Purpose:** Registers NotificationService and NotificationInitViewModel for dependency injection

### 4. App.kt
**What:** App entry point  
**Location:** `App.kt`  
**Purpose:** Creates NotificationInitViewModel on startup (which triggers initialization)

---

## API Reference

### NotificationService Methods

```kotlin
// Check permission
suspend fun hasPermission(): Boolean

// Request permission
suspend fun requestPermission(): Boolean

// Check and request if needed
suspend fun ensurePermission(): Boolean

// Get FCM token
suspend fun getToken(): String?

// Listen for token updates
fun onTokenUpdate(callback: (String) -> Unit)

// Listen for push notifications (foreground)
fun onReceivePushNotification(
    onNotification: (title: String?, body: String?, data: PayloadData) -> Unit
)

// Listen for notification clicks
fun onNotificationClicked(callback: (PayloadData) -> Unit)

// Send local notification
fun sendLocalNotification(title: String, body: String)
```

---

## Build & Run

```bash
# Android
./gradlew installDebug

# Check Android logs
adb logcat | grep NotificationInit

# iOS (run from Xcode)
# Or from terminal:
cd iosApp
xcodebuild -workspace iosApp.xcworkspace \
  -scheme iosApp \
  -destination 'platform=iOS Simulator,name=iPhone 15'
```

---

## Summary

✅ **Setup Complete**
- Auto permission request on startup
- FCM token handling
- Notification listeners active
- Cross-platform (Android & iOS)
- Comprehensive logging

✅ **Ready to Use**
- Send local notifications anywhere
- Inject `NotificationService` via Koin
- Check logs for FCM token
- Test with Firebase Console

✅ **Ready to Customize**
- Send token to your backend
- Handle notification navigation
- Add custom in-app notifications
- Implement your own logic

---

## Quick Commands

```kotlin
// Send notification
notificationService.sendLocalNotification("Title", "Body")

// Get token
val token = notificationService.getToken()

// Check permission
val hasPermission = notificationService.hasPermission()

// Request permission
val granted = notificationService.requestPermission()

// Ensure permission (check + request if needed)
val granted = notificationService.ensurePermission()
```

---

## Need Help?

1. **Check logs** - Filter by `NotificationInit`
2. **Test locally** - Use the test button example above
3. **Test push** - Use Firebase Console
4. **Check Firebase** - Verify `google-services.json` and project setup
5. **Review code** - Check `NotificationInitViewModel.kt` for customization points

---

**🎉 Your notification system is ready to use! Run the app and check the logs.**

