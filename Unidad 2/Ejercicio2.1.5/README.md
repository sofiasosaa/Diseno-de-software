# README — Ejercicio 2.1.5: Controlador único de hardware

**Unidad 2 · Patrón:** Singleton

## Descripción
Coordina el acceso exclusivo a un recurso físico de hardware mediante una única instancia de control para evitar conflictos entre solicitudes simultáneas.

## Cómo está resuelto
* Constructor privado y acceso único mediante `getInstancia()`.
* Sincronización en los métodos de operación para evitar acceso concurrente inconsistente al dispositivo.
* Control de estado del hardware (inicializado, ocupado, disponible).

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `ControladorHardware` | Clase | Singleton principal |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.1.5/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de ControladorHardware: true
Hardware inicializado correctamente
Comando ejecutado sobre el dispositivo