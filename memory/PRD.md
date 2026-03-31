# Kai-CodexUI Merged Application PRD

## Original Problem Statement
Combine the sources Kai and CodexUI into one app with seamless integration - all features in Kai to access CodexUI.

## Architecture
- **Multi-module Android project** with Gradle KTS
- `:app` (Kai) - Main Android application hub
- `:codexui` - Library module for CodexUI server management

## Tech Stack
- Kotlin 2.0.21
- Jetpack Compose with Material3
- Android Gradle Plugin 8.7.3
- Target/Compile SDK: 35
- Min SDK: 26
- Navigation Compose 2.8.7

## What's Been Implemented (Jan 2026)

### Core Integration
- [x] Unified MainActivity with shared ViewModel
- [x] Bottom navigation between Kai home and CodexUI
- [x] Real-time state sharing between screens
- [x] Quick controls on Kai home for CodexUI server

### UI/UX Enhancements
- [x] Custom Material3 theme with dark/light mode
- [x] Animated status cards with visual indicators
- [x] Expandable configuration sections
- [x] Quick action cards with horizontal scroll
- [x] Server logs viewer with collapsible panel
- [x] Smooth entrance animations

### CodexUI Features
- [x] Gateway host/port configuration
- [x] Proxy enable/disable with settings
- [x] Public URL configuration
- [x] Start/Stop server controls
- [x] Health check trigger
- [x] Rolling server logs (200 entries)

### Kai Hub Features
- [x] Dashboard with CodexUI server status
- [x] Quick start/stop buttons
- [x] Health check from home
- [x] Recent activity feed
- [x] Quick navigation to configurations

## Files Structure
```
/app/
├── app/
│   └── src/main/java/com/mankeluvsit/kaicodexui/
│       ├── MainActivity.kt
│       └── ui/
│           ├── theme/Theme.kt
│           ├── components/StatusCard.kt
│           └── screens/KaiHomeScreen.kt
├── codexui/
│   └── src/main/java/com/mankeluvsit/codexui/
│       ├── model/
│       │   ├── CodexServerConfig.kt
│       │   └── CodexServerState.kt
│       ├── service/CodexServerController.kt
│       └── ui/
│           ├── CodexServerViewModel.kt
│           └── CodexServerManagementScreen.kt
```

## Backlog / Future Enhancements
- P1: Actual network server implementation (currently simulated)
- P1: Persistent configuration storage
- P2: WebSocket real-time log streaming
- P2: Telegram bridge integration
- P3: Server statistics dashboard
- P3: Multi-server profile support
