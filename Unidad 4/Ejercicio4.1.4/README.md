# Ejercicio 4.1.4: Alerta de stock bajo

**Unidad 4** · Patrón: **Observer**

## Descripción

Un producto de inventario avisa a Compras y a Marketing cuando su stock cae por debajo del umbral.

## Cómo está resuelto

- `ProductoInventario.registrarVenta(cantidad)` descuenta stock y solo notifica cuando queda por debajo del umbral.
- `DepartamentoCompras` calcula cuántas unidades pedir y `SistemaMarketing` activa una campaña.
- En la primera venta el stock sigue sobre el umbral y no hay avisos; en la segunda se disparan ambos.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `DepartamentoCompras` | Clase | implementa `ObservadorStock` |
| `ObservadorStock` | Interfaz | — |
| `ProductoInventario` | Clase | — |
| `SistemaMarketing` | Clase | implementa `ObservadorStock` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.1.4/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
--- Nueva venta ---
[COMPRAS] Orden de reabastecimiento para [NB-15] Notebook Pro 15 (stock: 4, umbral: 5) -> Pedir 11 u.
[MARKETING] Activando campaña 'Últimas unidades' para Notebook Pro 15 (4 disponibles).
```
