# FanRadio

Aplicación Android nativa que simula una radio y permite descubrir emisoras usando la API pública de [Radio Browser](https://api.radio-browser.info/).

## Estado actual

La aplicación tiene una pantalla inicial de Compose y navegación base. La arquitectura de dominio, datos, favoritos, historial y reproducción está definida como objetivo inicial, pero aún debe implementarse.

La compilación actual está bloqueada por referencias incompletas en `fanradioService.kt` (`Params`, `GITHUB_URL`, `getTimeout()` y `getProxy()`).

## Arquitectura objetivo

Se usará Clean Architecture estricta con MVVM:

```text
app / presentation -> domain <- data
                         ^
                     playback
```

- `domain`: modelos, contratos de repositorio y casos de uso en Kotlin puro.
- `data`: Retrofit/OkHttp, Room, DTOs, entidades, mappers e implementaciones.
- `presentation`: Compose, navegación, eventos y ViewModels con `StateFlow`.
- `playback`: Media3 detrás de una abstracción consumida por el dominio o la presentación.

## Stack

Kotlin, Jetpack Compose, MVVM, Coroutines, Flow, Retrofit, OkHttp, Room, Koin y AndroidX Media3.

La separación de interfaces y dependencias está pensada para facilitar una futura migración a KMP y Compose Multiplatform.

## Desarrollo

```bash
./gradlew test
./gradlew assembleDebug
```

El SDK local se configura mediante `local.properties`, que no debe versionarse.

## Documentación del proyecto

- `AGENTS.md`: contexto e instrucciones para agentes de IA.
- `RULES.md`: reglas de implementación y revisión.
- `ROADMAP.md`: fases y entregables del proyecto.
- `.opencode/skills/radioGenius/`: guía y memoria de integración de proveedores
  de directorios de emisoras.
