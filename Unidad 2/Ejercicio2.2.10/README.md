# README — Ejercicio 2.2.10: Agenda centralizada de consultorios

**Unidad 2 · Patrón:** Singleton

## Descripción
Centraliza la asignación y consulta de turnos en consultorios mediante una única agenda para evitar superposiciones horarias.

## Cómo está resuelto
* Constructor privado y acceso global único mediante `getInstancia()`.
* Gestión de objetos `ReservaTurno` y validación de disponibilidad en `AgendaConsultorios`.
* Consulta de reservas y programación de turnos desde `Main`.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `AgendaConsultorios` | Clase | Singleton principal |
| `ReservaTurno` | Clase | Modelo de reserva de turno |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.2.10/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de AgendaConsultorios: true
Turno reservado en agenda correctamente