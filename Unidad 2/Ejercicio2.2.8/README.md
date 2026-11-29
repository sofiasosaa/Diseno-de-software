# README — Ejercicio 2.2.8: Libro centralizado de movimientos de insumos

**Unidad 2 · Patrón:** Singleton

## Descripción
Registra todas las entradas, salidas y ajustes de insumos en un único libro de movimientos para mantener el control de existencias.

## Cómo está resuelto
* Constructor privado y acceso global único mediante `getInstancia()`.
* Registro estructurado de `MovimientoInsumo` clasificado según `TipoMovimientoInsumo`.
* Consulta de movimientos y control de stock desde `LibroMovimientosInsumos`.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `LibroMovimientosInsumos` | Clase | Singleton principal |
| `MovimientoInsumo` | Clase | Modelo de movimiento de insumo |
| `TipoMovimientoInsumo` | Enum / Clase | Tipo de movimiento registrado |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.2.8/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de LibroMovimientosInsumos: true
Movimiento de insumo registrado correctamente