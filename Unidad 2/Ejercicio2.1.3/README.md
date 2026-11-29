# README — Ejercicio 2.1.3: Registro centralizado de eventos (Logger)

**Unidad 2 · Patrón:** Singleton

## Descripción
Provee un único registrador de logs para toda la aplicación, permitiendo escribir mensajes informativos, advertencias y errores de forma ordenada y consistente.

## Cómo está resuelto
* Instancia única accesible desde cualquier clase mediante `getInstancia()`.
* Constructor privado para impedir que cada módulo cree su propio registrador.
* Escritura sincronizada de eventos con marca de tiempo y nivel de severidad.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `Logger` | Clase | Singleton principal |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.1.3/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de Logger: true
[INFO] Inicio de la aplicación
[WARN] Memoria disponible baja
[ERROR] Fallo al procesar solicitud