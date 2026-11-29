# Ejercicio 4.1.1: Estación meteorológica y pantallas

**Unidad 4** · Patrón: **Observer**

## Descripción

Una estación meteorológica avisa su temperatura a las pantallas suscritas.

## Cómo está resuelto

- `EstacionMeteorologica` mantiene la lista de `ObservadorTemperatura` con `suscribir` y `desuscribir`.
- `setTemperatura(...)` notifica a todos los suscritos.
- Una pantalla desuscrita deja de recibir actualizaciones.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `EstacionMeteorologica` | Clase | — |
| `ObservadorTemperatura` | Interfaz | — |
| `PantallaEdificio` | Clase | implementa `ObservadorTemperatura` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.1.1/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Pantalla Hall Principal] Temperatura actual: 24.5 °C
[Pantalla Patio Central] Temperatura actual: 24.5 °C
[Pantalla Hall Principal] Temperatura actual: 27.0 °C
```