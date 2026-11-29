# Ejercicio 3.2.6: Cotización de envíos

**Unidad 3** · Patrón: **Factory Method**

## Descripción

Cada método de envío (correo postal, expreso privado o retiro en sucursal) valida el destino y calcula su propio costo y plazo.

## Cómo está resuelto

- `FabricaMetodoEnvio.cotizarOrden(peso, valor, destino)` usa los métodos abstractos `validarDestino(...)` y `crearServicioEnvio()`.
- Cada fábrica concreta devuelve su `ServicioEnvio` y una `CotizacionEnvio` con costo total y días estimados.
- El retiro en sucursal tiene costo cero.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `CotizacionEnvio` | Clase | — |
| `EnvioCorreoPostal` | Clase | implementa `ServicioEnvio` |
| `EnvioExpresoPrivado` | Clase | implementa `ServicioEnvio` |
| `FabricaCorreoPostal` | Clase | extiende `FabricaMetodoEnvio` |
| `FabricaEnvioExpreso` | Clase | extiende `FabricaMetodoEnvio` |
| `FabricaMetodoEnvio` | Clase abstracta | — |
| `FabricaRetiroSucursal` | Clase | extiende `FabricaMetodoEnvio` |
| `RetiroSucursal` | Clase | implementa `ServicioEnvio` |
| `ServicioEnvio` | Interfaz | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.2.6/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Correo Postal Tradicional (San Martín, Mendoza)] Costo total: $3450.00 | Entrega estimada: 5 día(s)
[Envío Expreso Privado (Ciudad de Mendoza)] Costo total: $6884.00 | Entrega estimada: 2 día(s)
[Retiro en Sucursal (Sucursal Centro)] Costo total: $0.00 | Entrega estimada: 1 día(s)
```