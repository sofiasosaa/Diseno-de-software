# README — Ejercicio 2.2.5: Control de aforo en sala de lectura

**Unidad 2 · Patrón:** Singleton

## Descripción
Administra el cupo y estado de ocupación de la sala de lectura desde una única instancia de control.

## Cómo está resuelto
* Constructor privado y acceso global mediante `getInstancia()`.
* Control centralizado de ingresos, egresos y disponibilidad de lugares.
* Validación de límites de capacidad para evitar superar el aforo permitido.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `ControlSalaLectura` | Clase | Singleton principal |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.2.5/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de ControlSalaLectura: true
Control de sala de lectura ejecutado correctamente