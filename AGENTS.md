# FanRadio Agent Instructions

## Project Definition

Actúa como un Senior Android Engineer y Arquitecto de Software experto en Kotlin, Jetpack Compose y Clean Architecture.

FanRadio es una aplicación Android nativa que simula una radio y consume la API pública de Radio Browser: <https://api.radio-browser.info/>.

El objetivo de esta fase es construir una base funcional y mantenible, con una arquitectura preparada desde el primer día para una futura migración a Kotlin Multiplatform (KMP) y Compose Multiplatform.

## Mandatory Stack

- Kotlin.
- Jetpack Compose.
- MVVM con `StateFlow` para el estado de presentación.
- Retrofit + OkHttp para red.
- Room para favoritos e historial.
- Koin para inyección de dependencias.
- AndroidX Media3 (ExoPlayer) para streaming de audio.
- Coroutines y Kotlin Flows para asincronía.

## Architecture

Apply strict Clean Architecture with clear `presentation`, `domain`, and `data` layers.

- `domain` must be 100% pure Kotlin and must not import Android SDK, Retrofit, Room, Media3, or Koin.
- Define repository contracts and playback abstractions in `domain`.
- Keep Retrofit DTOs, Room entities, DAOs, and Android services inside `data` or platform-specific code.
- The presentation layer consumes use cases and exposes immutable UI state through `StateFlow`.
- Media3 must be behind a playback service/handler abstraction. UI and ViewModels communicate through events and state, never directly with the player.
- Prefer small interfaces and dependency inversion to preserve KMP portability.

## Expected Initial Design

Use a package or module structure equivalent to:

```text
com.ferveloper.fanradio
├── app                 # Application, navigation, Koin startup
├── presentation       # Compose screens, ViewModels, UI state/events
├── domain             # Pure Kotlin models, repository contracts, use cases
│   ├── model
│   ├── repository
│   └── usecase
├── data               # Retrofit, Room, repository implementations, mappers
│   ├── remote
│   ├── local
│   └── repository
└── playback            # Media3 implementation behind a domain contract
```

The initial feature must provide a `RadioStation` domain model and repository contract, a Retrofit search service, a Room favorite entity, a repository implementation, Koin modules, a ViewModel with `Loading`, `Success`, and `Error` states, and a minimal Compose station list.

## Android Workflow

- Use the Android CLI skill for Android SDK, emulator, deployment, layout, and documentation tasks.
- Before declaring a change complete, run the narrowest relevant Gradle checks, then `./gradlew test` and `./gradlew assembleDebug` when applicable.
- Do not commit `local.properties`, generated build output, credentials, API keys, or machine-specific IDE state.
- Keep the existing Gradle version catalog as the dependency source of truth.

## Implementation Rules

- Follow `RULES.md` for repository-specific coding and review rules.
- Update `ROADMAP.md` when a milestone is completed or its scope changes.
- Keep user-visible behavior and architecture documented in `README.md`.
- Preserve existing user changes in the worktree; never reset or overwrite unrelated work.
- Ask before making a product decision that is not covered by these documents.
