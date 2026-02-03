# TrackFinBuddy

TrackFinBuddy is a completely offline, student-friendly money management app for daily expenses, payment sources, and shared expense tracking with friends. It uses a local Room database with no accounts, no cloud sync, and no network permissions.

## Highlights
- Material 3 design with light/dark mode support.
- Manual-only expense entry with categories, dates, and notes.
- Local friend management with split-expense tracking.
- Offline insights for monthly and category summaries.

## Quick start
This repository provides a Kotlin + Jetpack Compose scaffold with MVVM-friendly layers and a Room schema ready for offline use.

- App entry: `app/src/main/java/com/trackfinbuddy/app/MainActivity.kt`
- UI navigation: `app/src/main/java/com/trackfinbuddy/app/ui/TrackFinApp.kt`
- Database schema: `app/src/main/java/com/trackfinbuddy/app/data/model`
- Architecture notes: `docs/architecture.md`
