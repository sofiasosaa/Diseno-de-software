# Ejercicio 3.2.4: Fábrica de generadores de facturas comerciales

**Unidad 3** · Patrón: **Factory Method**

## Descripción

Cada fábrica emite un tipo de comprobante de venta con su propio cálculo de impuestos: la factura A en PDF suma 21% de IVA y el ticket simplificado de caja suma 5% de recargo. Antes de emitir, se valida que el subtotal sea mayor que cero.

## Cómo está resuelto

- `FabricaComprobantesVenta` define dos métodos `final` que fijan el flujo: `crearGeneradorValidado(subtotal)` valida el monto y `emitirComprobante(...)` genera el comprobante.
- El método fábrica `crearGenerador()` es abstracto y protegido: cada subclase decide qué generador instanciar.
- `FabricaFacturaPDF` crea `FacturaEstandarPDF` y `FabricaTicketCaja` crea `TicketSimplificadoCaja`.
- Si el subtotal es menor o igual a cero, se lanza `IllegalArgumentException`.
- El código cliente trabaja solo con `FabricaComprobantesVenta` y la interfaz `GeneradorComprobanteVenta`.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `FabricaComprobantesVenta` | Clase abstracta | — |
| `FabricaFacturaPDF` | Clase | extiende `FabricaComprobantesVenta` |
| `FabricaTicketCaja` | Clase | extiende `FabricaComprobantesVenta` |
| `FacturaEstandarPDF` | Clase | implementa `GeneradorComprobanteVenta` |
| `GeneradorComprobanteVenta` | Interfaz | — |
| `TicketSimplificadoCaja` | Clase | implementa `GeneradorComprobanteVenta` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.2.4/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
=== FACTURA A (PDF) N° 0001-00000412 ===
Concepto: Servicio de consultoría
Subtotal: $50000.00 | IVA (21%): $10500.00 | Total: $60500.00

*** TICKET SIMPLIFICADO #TK-889 ***
Compra en mostrador
Neto: $12000.00 | Recargo Caja (5%): $600.00 | A pagar: $12600.00
```