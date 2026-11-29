# Ejercicio 3.1.4: Generador de reportes financieros (PDF y CSV)

**Unidad 3** · Patrón: **Factory Method**

## Descripción

El mismo reporte (título, encabezados y filas) se exporta en distintos formatos según el generador usado.

## Cómo está resuelto

- `GeneradorReportesFinancieros` define el flujo y delega en `crearExportador()`.
- `GeneradorReportePDF` y `GeneradorReporteCSV` devuelven su `ExportadorReporte`.
- Los datos del reporte no cambian: solo cambia el formato de salida.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `ExportadorCSV` | Clase | implementa `ExportadorReporte` |
| `ExportadorPDF` | Clase | implementa `ExportadorReporte` |
| `ExportadorReporte` | Interfaz | — |
| `GeneradorReporteCSV` | Clase | extiende `GeneradorReportesFinancieros` |
| `GeneradorReportePDF` | Clase | extiende `GeneradorReportesFinancieros` |
| `GeneradorReportesFinancieros` | Clase abstracta | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.1.4/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
=== PDF REPORT: Balance Mensual Noviembre ===
Columnas: Cuenta | Debe | Haber
  [fila] Caja | 150000.00 | 0.00
  [fila] Ventas | 0.00 | 150000.00
%%EOF

# Balance Mensual Noviembre
Cuenta,Debe,Haber
Caja,150000.00,0.00
Ventas,0.00,150000.00
```