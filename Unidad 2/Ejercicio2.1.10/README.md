# README — Ejercicio 2.1.10: Auditoría centralizada de seguridad

**Unidad 2 · Patrón:** Singleton

## Descripción
Registra de manera centralizada e inalterable los eventos críticos de seguridad y acceso del sistema mediante una única instancia de auditoría.

## Cómo está resuelto
* Constructor privado y acceso global único mediante `getInstancia()`.
* Almacenamiento sincronizado de objetos `RegistroAuditoria` con detalle de usuario, acción y resultado.
* Consulta de historial completo de eventos auditados sin permitir alteración directa de los registros.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `AuditorSeguridad` | Clase | Singleton principal |
| `RegistroAuditoria` | Clase | Modelo inmutable de evento auditado |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.1.10/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de AuditorSeguridad: true
Evento auditado: Inicio de sesión exitoso
Total de registros de auditoría: 2