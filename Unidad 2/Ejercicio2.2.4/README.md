# README — Ejercicio 2.2.4: Gestor centralizado de préstamos

**Unidad 2 · Patrón:** Singleton

## Descripción
Coordina el registro y control de préstamos activos desde un único gestor para evitar duplicaciones o inconsistencias entre mostradores.

## Cómo está resuelto
* Constructor privado y acceso global único mediante `getInstancia()`.
* Registro de operaciones mediante objetos `RegistroPrestamo`.
* Interacción desde el mostrador y consulta de préstamos registrados.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `GestorPrestamos` | Clase | Singleton principal |
| `RegistroPrestamo` | Clase | Modelo de registro de préstamo |
| `MostradorPrestamos` | Clase | Punto de operación de préstamos |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.2.4/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de GestorPrestamos: true
Préstamos registrados correctamente