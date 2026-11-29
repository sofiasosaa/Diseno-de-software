# Ejercicio 4.2.4: Lista de deseos con alertas de precio

**Unidad 4** · Patrón: **Observer**

## Descripción

Un producto deseado avisa al cliente solo cuando su precio baja, indicando el porcentaje de descuento.

## Cómo está resuelto

- `actualizarPrecio(...)` notifica únicamente si el nuevo precio es menor al anterior.
- `AlertaCorreoDeseos` y `AvisoPanelWeb` muestran el aviso por su canal.
- En el ejemplo, la subida a $105000 no avisa y la baja a $85000 notifica a ambos.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `AlertaCorreoDeseos` | Clase | implementa `ObservadorPrecio` |
| `AvisoPanelWeb` | Clase | implementa `ObservadorPrecio` |
| `ObservadorPrecio` | Interfaz | — |
| `ProductoDeseado` | Clase | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.2.4/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[EMAIL -> cliente@tienda.com] ¡Bajó 'Auriculares Inalámbricos'! De $105000.00 a $85000.00 (19.0% OFF)
[PANEL WEB - DESTACADO] Gran oferta en Auriculares Inalámbricos: -19.0% ($85000.00)
```