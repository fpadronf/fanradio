# Repository Rules

## Código

- Escribir Kotlin idiomático, conciso y explícito en los límites de arquitectura.
- Mantener el dominio libre de imports de Android y frameworks de infraestructura.
- No acceder a Retrofit, Room, Koin o Media3 desde Composables.
- No exponer tipos mutables; usar `StateFlow`/`SharedFlow` inmutables hacia la UI.
- Mantener DTOs y entidades separados de los modelos de dominio mediante mappers.
- Usar nombres descriptivos y evitar clases con nombres no idiomáticos como `fanradioService`.
- No añadir abstracciones sin un consumidor real o una necesidad de portabilidad clara.

## Dependencias

- Declarar versiones en `gradle/libs.versions.toml`.
- Preferir Koin sobre Hilt.
- Ocultar dependencias Android/JVM detrás de interfaces de dominio.
- No introducir una librería nueva sin justificar su función y su impacto KMP.

## Pruebas y verificación

- Cada caso de uso debe tener pruebas unitarias cuando su lógica no sea trivial.
- Verificar estados Loading, Success, Error y vacío en ViewModels/presentación.
- Ejecutar `./gradlew test` y `./gradlew assembleDebug` antes de cerrar una tarea relevante.
- No declarar una tarea terminada si la compilación o las pruebas fallan sin documentarlo.

## Git y seguridad

- Usar commits pequeños y con mensajes imperativos.
- No versionar `local.properties`, `.gradle/`, `build/`, secretos, tokens ni archivos generados.
- Revisar `git diff` y `git status` antes de cualquier commit.
- No reescribir historial ni eliminar cambios ajenos.
