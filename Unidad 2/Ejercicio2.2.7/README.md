# README — Ejercicio 2.2.7: Emisor centralizado de turnos

**Unidad 2 · Patrón:** Singleton

## Descripción
Genera y asigna números de turno de forma correlativa y única desde un emisor central para evitar duplicados en recepción.

## Cómo está resuelto
* Constructor privado y punto de acceso global mediante `getInstancia()`.
* Generación correlativa y segura de objetos `TurnoEmitido` desde `EmisorTurnos`.
* Emisión de turnos invocada desde `TerminalRecepcion`.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `EmisorTurnos` | Clase | Singleton principal |
| `TurnoEmitido` | Clase | Modelo del turno generado |
| `TerminalRecepcion` | Clase | Terminal que solicita turnos |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.2.7/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de EmisorTurnos: true
Turno emitido: T-001