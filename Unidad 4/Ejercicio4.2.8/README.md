# Ejercicio 4.2.8: Inventario de almacén con módulos suscritos

**Unidad 4** · Patrón: **Observer**

## Descripción

Cada ajuste de stock de un producto se notifica a los módulos de facturación y de estadísticas.

## Cómo está resuelto

- `ajustarStock(delta)` modifica el stock y notifica a los `ObservadorInventario`.
- `ModuloFacturacionInventario` solo prepara comprobante cuando el ajuste es una salida (negativo).
- `ModuloEstadisticasInventario` registra cada movimiento con el stock anterior y el nuevo.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `ModuloEstadisticasInventario` | Clase | implementa `ObservadorInventario` |
| `ModuloFacturacionInventario` | Clase | implementa `ObservadorInventario` |
| `ObservadorInventario` | Interfaz | — |
| `ProductoAlmacen` | Clase | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.2.8/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Facturación] Preparando comprobante por 3 unidad(es) de SKU TEC-MEC-01
[Estadísticas] Movimiento #1 en TEC-MEC-01: 20 -> 17
[Estadísticas] Movimiento #2 en TEC-MEC-01: 17 -> 27
```