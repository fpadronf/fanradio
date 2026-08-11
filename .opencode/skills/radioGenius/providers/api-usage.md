# Datos de uso de APIs de radio

Este documento es la memoria operativa de los proveedores considerados por
FanRadio. Los endpoints y límites deben confirmarse contra la documentación
oficial antes de implementar producción; no contiene secretos ni claves.

## 1. Principal: Radio Browser

- Base: <https://api.radio-browser.info/>.
- Uso: búsquedas y descubrimiento de emisoras globales.
- Integración prevista: Retrofit + OkHttp en `data`, con DTOs y mappers propios.
- Autenticación: pública según la información disponible para este proyecto;
  no asumir una API key.
- Fallback: cualquier error de red, timeout, respuesta HTTP no exitosa o payload
  inválido debe permitir probar la siguiente fuente.
- Precaución: no acoplar el dominio a sus rutas o nombres de campos.

## 2. Fallback prioritario: Icecast Directory API

- Proveedor: Xiph.org Yellow Pages.
- Endpoint de directorio indicado: `http://dir.xiph.org/yp.json`.
- Respuesta: un array JSON grande con emisoras activas de servidores Icecast.
- Autenticación: pública y gratuita; no requiere API key.
- Búsqueda: no se delega al servidor. Descargar, mapear y filtrar localmente
  por país, nombre, género u otros campos disponibles; valorar caché temporal
  en Room si el volumen lo requiere.
- Ventajas: fuente pública, adecuada para recuperación de emergencia y sin la
  dependencia directa del catálogo de Radio Browser.
- Limitaciones: solo cubre la red Icecast, no Shoutcast; el directorio puede
  ser voluminoso y contener emisoras que cambien de disponibilidad.
- Implementación: `IcecastDataSource` independiente y mapper a `RadioStation`.

> Nota de transporte: el endpoint indicado usa HTTP. Confirmar disponibilidad
> HTTPS, políticas de cleartext y compatibilidad con la configuración de red de
> Android antes de incorporarlo a la aplicación.

## 3. Candidatos freemium: RapidAPI (por ejemplo, 50K Radio Stations API)

- Modelo: endpoints REST de terceros como búsquedas, países y categorías.
- Autenticación: normalmente headers y una API key de RapidAPI.
- Coste/límites: planes gratuitos limitados, habitualmente del orden de 100 a
  500 llamadas mensuales según el producto; confirmar el plan concreto.
- Ventajas: JSON estructurado y fácil de consumir con Retrofit.
- Riesgos: algunos wrappers consultan Radio Browser internamente. Verificar la
  independencia de la fuente para no perder el fallback durante una caída del
  proveedor principal; controlar cuotas y costes.
- Estado: no habilitar hasta seleccionar un producto concreto y custodiar la
  clave fuera del repositorio.

## 4. Dar.fm API

- Uso: API REST clásica con búsqueda por género, formato o popularidad.
- Catálogo: potencialmente diferente y extenso frente a Radio Browser.
- Autenticación: requiere registro y una API key o partner token.
- Ventajas: fuente alternativa con catálogo propio.
- Riesgos: documentación posiblemente legacy, disponibilidad y condiciones
  deben confirmarse antes de depender de ella.
- Estado: candidato posterior; no almacenar el token en código ni en Git.

## 5. Shoutcast / Radionomy

- Uso: directorio histórico con categorización y calidad de datos alta.
- Ventajas: cobertura y clasificación potencialmente superiores.
- Acceso: red comercial operada por Targetspot; requiere solicitar acceso al
  programa de partners, no es una API pública libre para esta fase.
- Estado: opción comercial futura si FanRadio escala o monetiza; no usar como
  fallback inicial.

## Estrategia común de encadenamiento

```text
RadioBrowserDataSource
        └─ fallo recuperable → IcecastDataSource
                                  └─ opcional → proveedor secundario validado
```

La interfaz de repositorio debe devolver modelos de dominio y un resultado
consistente. La cadena se configura mediante Koin en `data`; ningún Composable
accede a Retrofit, headers, Room o APIs externas. Deduplicar por un identificador
estable cuando exista y, como segunda opción, por una combinación normalizada de
URL de streaming y nombre.
