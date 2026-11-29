# Ejercicio 3.1.6: Procesamiento de órdenes de pago

**Unidad 3** · Patrón: **Factory Method**

## Descripción

Cada medio de pago aplica su propia regla de cobro: tarjeta con 5% de recargo, transferencia sin recargo y monedero con comisión fija de $150.

## Cómo está resuelto

- `ProcesadorOrdenPago.procesarOrden(...)` valida el monto contra `montoMinimo()` y luego cobra con la pasarela creada por `crearPasarela()`.
- Los procesadores de tarjeta, transferencia y monedero implementan esos dos métodos abstractos.
- Cada `PasarelaCobro` devuelve un `ComprobantePago` con monto base y monto final.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `CobroMonederoDigital` | Clase | implementa `PasarelaCobro` |
| `CobroTarjetaCredito` | Clase | implementa `PasarelaCobro` |
| `CobroTransferencia` | Clase | implementa `PasarelaCobro` |
| `ComprobantePago` | Clase | — |
| `PasarelaCobro` | Interfaz | — |
| `ProcesadorMonedero` | Clase | extiende `ProcesadorOrdenPago` |
| `ProcesadorOrdenPago` | Clase abstracta | — |
| `ProcesadorTarjeta` | Clase | extiende `ProcesadorOrdenPago` |
| `ProcesadorTransferencia` | Clase | extiende `ProcesadorOrdenPago` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.1.6/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
Comprobante [Tarjeta de Crédito] Base: $20000.0 | Final: $21000.0 | Orden ORD-501 (recargo 5%: $1000.0)
Comprobante [Transferencia Bancaria] Base: $12500.0 | Final: $12500.0 | Orden ORD-502 (sin recargo)
Comprobante [Monedero Digital] Base: $5000.0 | Final: $5150.0 | Orden ORD-503 (comisión fija: $150.0)
```