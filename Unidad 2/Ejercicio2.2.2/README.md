# README — Ejercicio 2.2.2: Bitácora centralizada de actividades

**Unidad 2 · Patrón:** Singleton

## Descripción
Registra los eventos de actividad del sistema en una única bitácora compartida para mantener un historial unificado.

## Cómo está resuelto
* Constructor privado y acceso global único mediante `getInstancia()`.
* Registro de instancias de `EventoActividad` en una lista centralizada.
* Consulta de eventos registrados desde el programa principal.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `BitacoraActividades` | Clase | Singleton principal |
| `EventoActividad` | Clase | Modelo de evento de actividad |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.2.2/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de BitacoraActividades: true
Actividades registradas en la bitácora