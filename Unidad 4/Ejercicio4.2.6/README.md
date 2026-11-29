# Ejercicio 4.2.6: Mesa de cambio de divisas

**Unidad 4** · Patrón: **Observer**

## Descripción

Cada cotización de una divisa se informa a un gráfico de tendencia, a una tabla de conversión y a una alarma por límite.

## Cómo está resuelto

- `CotizacionDivisa` es un `record` con valor anterior, valor actual y diferencia porcentual.
- `AlarmaLimiteDivisa` avisa cuando la cotización alcanza el límite configurado.
- Observadores en `CopyOnWriteArrayList` y valores previos en `ConcurrentHashMap`.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `AlarmaLimiteDivisa` | Clase | implementa `ObservadorDivisa` |
| `CotizacionDivisa` | Record | — |
| `GraficoTendenciaDivisa` | Clase | implementa `ObservadorDivisa` |
| `MesaCambioDivisas` | Clase | — |
| `ObservadorDivisa` | Interfaz | — |
| `TablaConversionDivisas` | Clase | implementa `ObservadorDivisa` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.2.6/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Gráfico Tendencia] ▲ USD: 1150.00 (+0.00%)
[Tabla Conversión] 100 USD = 115000.00 ARS (previo: 115000.00)
[Gráfico Tendencia] ▲ USD: 1210.00 (+5.22%)
[Tabla Conversión] 100 USD = 121000.00 ARS (previo: 115000.00)
[ALARMA LÍMITE] USD alcanzó 1210.00 (límite 1200.00)
[Gráfico Tendencia] ▲ EUR: 1280.00 (+0.00%)
[Tabla Conversión] 100 EUR = 128000.00 ARS (previo: 128000.00)
[ALARMA LÍMITE] EUR alcanzó 1280.00 (límite 1200.00)
```