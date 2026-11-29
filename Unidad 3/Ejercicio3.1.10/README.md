# Ejercicio 3.1.10: Comprobantes fiscales por país

**Unidad 3** · Patrón: **Factory Method + Singleton**

## Descripción

Una fábrica central emite comprobantes fiscales electrónicos de Argentina y Chile, cada uno con su formato y su firma digital, incluso con emisión concurrente.

## Cómo está resuelto

- `FabricaComprobantesFiscales` es un Singleton con doble verificación (`volatile` + `synchronized`).
- `ContextoFiscal` lleva país, identificador fiscal, monto y datos propios de cada jurisdicción.
- `EmisorFiscalArgentina` y `EmisorFiscalChile` implementan `EmisorFiscal` y generan el comprobante y la firma (`MessageDigest`).
- Se emiten seis comprobantes chilenos desde un pool de hilos.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `ComprobanteFiscalElectronico` | Clase final | — |
| `ContextoFiscal` | Clase final | — |
| `EmisorFiscal` | Interfaz | — |
| `EmisorFiscalArgentina` | Clase | implementa `EmisorFiscal` |
| `EmisorFiscalChile` | Clase | implementa `EmisorFiscal` |
| `FabricaComprobantesFiscales` | Clase final | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.1.10/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[AR] CAE/Auth: 741258963014B | Firma: 75909917cf26d9f978abbb0f
<ComprobanteAR><CUIT>30-71234567-8</CUIT><PtoVenta>0005</PtoVenta><Tipo>B</Tipo><Total>125000.0</Total><CAE>741258963014B</CAE><FirmaDigital>75909917cf26d9f978abbb0f</FirmaDigital></Compr...
Emitido en hilo pool-1-thread-5 -> CL-DTE-105
Emitido en hilo pool-1-thread-3 -> CL-DTE-103
Emitido en hilo pool-1-thread-4 -> CL-DTE-104
Emitido en hilo pool-1-thread-2 -> CL-DTE-102
Emitido en hilo pool-1-thread-6 -> CL-DTE-106
Emitido en hilo pool-1-thread-1 -> CL-DTE-101
```

> **Nota:** El orden de las líneas `Emitido en hilo ...` cambia entre ejecuciones.