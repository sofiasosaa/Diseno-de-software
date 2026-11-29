# Ejercicio 4.1.7: Portal de noticias por categoría

**Unidad 4** · Patrón: **Observer**

## Descripción

Los lectores se suscriben a categorías y solo reciben las noticias de las categorías que eligieron.

## Cómo está resuelto

- Los suscriptores se indexan por categoría en un `Map` (con `computeIfAbsent`).
- `Noticia` es un `record` con categoría, título y resumen.
- `cancelarSuscripcion(categoria, lector)` detiene los envíos de esa categoría.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `LectorPortal` | Clase | implementa `SuscriptorNoticias` |
| `Noticia` | Record | — |
| `PortalNoticias` | Clase | — |
| `SuscriptorNoticias` | Interfaz | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.1.7/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Bandeja de Ana] (Tecnología) Nuevo estándar Java - Mejoras en rendimiento y concurrencia.
[Bandeja de Bruno] (Tecnología) Nuevo estándar Java - Mejoras en rendimiento y concurrencia.
[Bandeja de Bruno] (Deportes) Final regional - Gran cierre de temporada.
[Bandeja de Ana] (Tecnología) Seguridad en la nube - Guía rápida de buenas prácticas.
```