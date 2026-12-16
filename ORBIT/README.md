# ORBIT — Personal Life Operating System

Repository: `orbit-personal-life-os` · Package: `com.orbit.app`
Platform: Android (minSdk 30) + Windows Desktop (JVM) · Kotlin Multiplatform + Compose Multiplatform

## Status
Phase 1 (bootstrap): Gradle sync, modul database (SQLDelight), app Android & Desktop minimal.

## Prasyarat
- JDK 17 (wajib, dipakai `jvmToolchain(17)`)
- Android Studio Ladybug (2024.2) atau lebih baru + Android SDK 35

## Build
```
./gradlew :apps:androidApp:assembleDebug
./gradlew :apps:desktopApp:run
./gradlew :apps:desktopApp:build
```
Windows: gunakan `gradlew.bat`.

## Struktur
- `apps/androidApp` — entry point Android
- `apps/desktopApp` — entry point Desktop
- `shared/core/database` — SQLDelight (Task, Settings, Device) + Koin module
