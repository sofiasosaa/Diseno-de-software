# Ejercicio 4.2.2: Monitor de red local

**Unidad 4** · Patrón: **Observer**

## Descripción

Un monitor de red avisa a la barra de herramientas y a la barra de estado cada vez que cambia el estado de la conexión.

## Cómo está resuelto

- `EstadoRed` es un `enum` con `CONECTADO`, `INTERMITENTE` y `DESCONECTADO`.
- `IconoBarraHerramientas` y `EtiquetaBarraEstado` reaccionan cada una a su manera.
- Los métodos del monitor están sincronizados.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `EstadoRed` | Enum | — |
| `EtiquetaBarraEstado` | Clase | implementa `ObservadorRed` |
| `IconoBarraHerramientas` | Clase | implementa `ObservadorRed` |
| `MonitorRedLocal` | Clase | — |
| `ObservadorRed` | Interfaz | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.2.2/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
Barra de herramientas -> [ICONO: WIFI_VERDE]
Barra de estado -> Red local activa y estable

Barra de herramientas -> [ICONO: WIFI_AMARILLO]
Barra de estado -> Conexión inestable, reintentando...

Barra de herramientas -> [ICONO: RED_ROJA_TACHADA]
Barra de estado -> Sin conexión a la red local
```