# Roadmap

## Fase 0: Base del repositorio

- [x] Inicializar Git y configurar el remoto de GitHub.
- [x] Documentar contexto, reglas y arquitectura objetivo.
- [x] Inicializar la configuración de OpenCode.
- [ ] Corregir el servicio incompleto de Radio Browser.
- [ ] Declarar y validar permisos de red.

## Fase 1: Arquitectura inicial

- [ ] Crear paquetes o módulos `domain`, `data`, `presentation` y `playback`.
- [ ] Definir `RadioStation`, estados de UI y contratos de repositorio en `domain`.
- [ ] Añadir casos de uso para búsqueda y favoritos.
- [ ] Configurar Koin sin filtrar dependencias Android al dominio.

## Fase 2: Descubrimiento de emisoras

- [ ] Implementar API Retrofit + OkHttp para Radio Browser.
- [ ] Implementar el fallback de https://api.radio-browser.info/.
- [ ] Implementar mapeos DTO a modelos de dominio.
- [ ] Crear ViewModel con `StateFlow` y estados Loading/Success/Error.
- [ ] Crear lista Compose de emisoras con estados vacío y error.

## Fase 3: Persistencia y reproducción

- [ ] Añadir Room para favoritos e historial.
- [ ] Implementar Media3 mediante un handler/servicio desacoplado.
- [ ] Añadir controles de reproducción, estación actual y recuperación de errores.

## Fase 4: Calidad y portabilidad

- [ ] Cubrir dominio, repositorios y ViewModels con pruebas.
- [ ] Añadir pruebas instrumentadas esenciales.
- [ ] Revisar accesibilidad, estados offline y rendimiento.
- [ ] Evaluar extracción de `domain` a un módulo KMP compartido.
