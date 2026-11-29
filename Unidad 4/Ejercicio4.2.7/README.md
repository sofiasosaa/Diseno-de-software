# Ejercicio 4.2.7: Plataforma de streaming con seguidores

**Unidad 4** · Patrón: **Observer**

## Descripción

Los usuarios siguen canales y reciben una alerta cuando un canal que siguen publica un video.

## Cómo está resuelto

- Los seguidores se indexan por canal en un `Map` (con `computeIfAbsent`).
- `VideoPublicado` es un `record` con canal, título y duración.
- `cancelarSuscripcion(canal, seguidor)` detiene las alertas de ese canal.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `GestorCanalesStreaming` | Clase | — |
| `SeguidorCanal` | Interfaz | — |
| `UsuarioStreaming` | Clase | implementa `SeguidorCanal` |
| `VideoPublicado` | Record | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.2.7/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Alerta para @carla_dev] Canal 'CodeLab' subió: "Patrones de diseño en Java" (940s)
[Alerta para @diego_tech] Canal 'CodeLab' subió: "Patrones de diseño en Java" (940s)
[Alerta para @diego_tech] Canal 'GamingArena' subió: "Torneo de fin de semana" (1500s)
[Alerta para @carla_dev] Canal 'CodeLab' subió: "Introducción a streams" (620s)
```