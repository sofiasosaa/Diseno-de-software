# Ejercicio 4.1.2: Reproductor multimedia con varias vistas

**Unidad 4** · Patrón: **Observer**

## Descripción

Tres vistas (barra inferior, miniatura flotante y widget de inicio) se actualizan al mismo tiempo cuando cambia el estado de reproducción.

## Cómo está resuelto

- `EstadoReproduccion` es un `enum` con los estados de reproducción.
- `ReproductorMultimedia.registrarVista(...)` agrega observadores `ObservadorReproductor`.
- `reproducirCancion`, `pausar` y `detener` notifican a las tres vistas, cada una con su propio formato.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `BarraInferiorControl` | Clase | implementa `ObservadorReproductor` |
| `EstadoReproduccion` | Enum | — |
| `ObservadorReproductor` | Interfaz | — |
| `ReproductorMultimedia` | Clase | — |
| `VentanaFlotanteMiniatura` | Clase | implementa `ObservadorReproductor` |
| `WidgetPantallaPrincipal` | Clase | implementa `ObservadorReproductor` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.1.2/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Barra Inferior] REPRODUCIENDO -> Cerati - Puente
[Miniatura Flotante] Estado: REPRODUCIENDO | Pista: Cerati - Puente
[Widget Home] Cerati - Puente [REPRODUCIENDO]

[Barra Inferior] PAUSADO -> Cerati - Puente
[Miniatura Flotante] Estado: PAUSADO | Pista: Cerati - Puente
[Widget Home] Cerati - Puente [PAUSADO]

[Barra Inferior] DETENIDO -> Cerati - Puente
[Miniatura Flotante] Estado: DETENIDO | Pista: Cerati - Puente
[Widget Home] Cerati - Puente [DETENIDO]
```