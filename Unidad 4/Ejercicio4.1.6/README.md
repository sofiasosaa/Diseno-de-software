# Ejercicio 4.1.6: Mercado bursátil con paneles y alertas

**Unidad 4** · Patrón: **Observer**

## Descripción

Cada actualización de cotización llega al gráfico, a la tabla resumen y a una alerta de volatilidad.

## Cómo está resuelto

- `CotizacionAccion` es un `record` con precio anterior, precio actual y variación porcentual.
- `AlertaVolatilidad` solo avisa si el valor absoluto de la variación alcanza el umbral configurado (3%).
- Los observadores se guardan en un `CopyOnWriteArrayList` y los precios previos en un `ConcurrentHashMap`.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `AlertaVolatilidad` | Clase | implementa `ObservadorCotizacion` |
| `CotizacionAccion` | Record | — |
| `MercadoBursatil` | Clase | — |
| `ObservadorCotizacion` | Interfaz | — |
| `PanelGraficoLineas` | Clase | implementa `ObservadorCotizacion` |
| `TablaResumenAcciones` | Clase | implementa `ObservadorCotizacion` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.1.6/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Gráfico Líneas] GGAL: $4200.00 (+0.00%)
[Tabla Resumen] GGAL | Anterior: $4200.00 | Actual: $4200.00
[Gráfico Líneas] GGAL: $4410.00 (+5.00%)
[Tabla Resumen] GGAL | Anterior: $4200.00 | Actual: $4410.00
[ALERTA VOLATILIDAD] GGAL varió +5.00% (umbral 3.00%)
[Gráfico Líneas] YPFD: $28500.00 (+0.00%)
[Tabla Resumen] YPFD | Anterior: $28500.00 | Actual: $28500.00
```