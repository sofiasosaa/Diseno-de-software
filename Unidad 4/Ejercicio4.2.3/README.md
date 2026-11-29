# Ejercicio 4.2.3: Marcador de juego y registro de récords

**Unidad 4** · Patrón: **Observer**

## Descripción

El marcador de un juego notifica cada cambio de puntaje a la pantalla y al registro de récords.

## Cómo está resuelto

- `sumarPuntos(puntos, motivo)` acumula el puntaje y notifica a los observadores.
- `RegistroRecords` conserva el máximo histórico.
- Tras desuscribir la pantalla, solo el registro de récords sigue recibiendo avisos.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `MarcadorJuego` | Clase | — |
| `ObservadorPuntuacion` | Interfaz | — |
| `PantallaJuegoConsola` | Clase | implementa `ObservadorPuntuacion` |
| `RegistroRecords` | Clase | implementa `ObservadorPuntuacion` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.2.3/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[PANTALLA] SCORE: 100 pts (Obstáculo destruido)
[RÉCORDS] Puntaje actual: 100 | Máximo histórico: 100
[PANTALLA] SCORE: 350 pts (Moneda dorada recolectada)
[RÉCORDS] Puntaje actual: 350 | Máximo histórico: 350
[RÉCORDS] Puntaje actual: 850 | Máximo histórico: 850
```