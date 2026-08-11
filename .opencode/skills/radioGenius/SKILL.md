---
name: radioGenius
description: Guía de FanRadio para integrar, evaluar y encadenar proveedores de directorios de emisoras.
---

# radioGenius

Usa esta skill cuando trabajes con descubrimiento de emisoras, proveedores de
directorios, fallbacks o la API de Radio Browser en FanRadio.

## Objetivo

Mantén `https://api.radio-browser.info/` como proveedor principal y diseña los
proveedores alternativos detrás de las mismas interfaces de `domain`. La UI y
los ViewModels no deben conocer qué proveedor respondió.

La información operativa y las advertencias por proveedor están en
[`providers/api-usage.md`](providers/api-usage.md). Actualiza ese documento
cuando se confirme un endpoint, formato, límite o requisito de autenticación.

## Reglas de integración

1. Define contratos agnósticos de infraestructura en `domain`.
2. Implementa cada proveedor como un datasource independiente dentro de `data`.
3. Convierte DTOs externos a `RadioStation` mediante mappers; nunca expongas
   DTOs a presentación o dominio.
4. Encadena las fuentes en `data` con Strategy o Chain of Responsibility:
   intenta Radio Browser primero y pasa al siguiente proveedor cuando falle la
   red, haya timeout, un estado HTTP no exitoso o una respuesta inválida.
5. Conserva el error original y el diagnóstico de las fuentes alternativas sin
   filtrar credenciales ni detalles sensibles a la UI.
6. El fallback debe recibir la misma consulta normalizada. Si una fuente no
   soporta búsqueda remota, descarga su directorio y filtra localmente en `data`
   (o mediante una caché temporal en Room).
7. No añadas una dependencia o una API de pago sin documentar su coste,
   autenticación, límites y fuente de datos independiente.
8. Las claves de RapidAPI, Dar.fm o cualquier partner deben llegar por
   configuración segura; nunca se escriben en el repositorio.

## Criterio para el fallback inicial

Prioriza Icecast Directory API (Xiph Yellow Pages) como fallback público y sin
autenticación. Trátalo como un volcado completo: el servidor no ofrece la
misma búsqueda que Radio Browser, por lo que el filtrado, la normalización y la
deduplicación pertenecen a `data`.

RapidAPI, Dar.fm y Shoutcast/Radionomy son fuentes conocidas y quedan
documentadas para evaluación posterior, no habilitadas automáticamente. Antes
de usarlas, comprueba que su catálogo sea independiente de Radio Browser y que
sus condiciones sean compatibles con FanRadio.

## Verificación

- Añade pruebas de mapeo, filtrado, deduplicación y selección de proveedor.
- Verifica éxito del proveedor principal, fallback activado, respuesta vacía y
  fallo total.
- Mantén `domain` en Kotlin puro y ejecuta las verificaciones Gradle relevantes
  antes de cerrar cambios.
