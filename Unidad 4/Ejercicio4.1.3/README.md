# Ejercicio 4.1.3: Auditoría de empleados con oyentes

**Unidad 4** · Patrón: **Observer**

## Descripción

Las altas, modificaciones y bajas de empleados se notifican a oyentes de auditoría: uno por consola y otro a un archivo.

## Cómo está resuelto

- `ServicioEmpleados` es el sujeto y `OyenteAuditoriaEmpleado` la interfaz del observador.
- `AuditorConsola` imprime el evento y `AuditorArchivo` lo escribe en `auditoria_empleados.log`.
- Tras `desuscribirAuditor(...)` el auditor de archivo ya no recibe la baja.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `AuditorArchivo` | Clase | implementa `OyenteAuditoriaEmpleado` |
| `AuditorConsola` | Clase | implementa `OyenteAuditoriaEmpleado` |
| `OyenteAuditoriaEmpleado` | Interfaz | — |
| `ServicioEmpleados` | Clase | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.1.3/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[AUDITORÍA CONSOLA] ALTA: Legajo EMP-01 - Valeria Paz
[AUDITORÍA ARCHIVO -> auditoria_empleados.log] Escrito: ALTA
[AUDITORÍA CONSOLA] MODIFICACIÓN: Legajo EMP-01 (Cambio de sector a Finanzas)
[AUDITORÍA ARCHIVO -> auditoria_empleados.log] Escrito: MODIFICACIÓN
[AUDITORÍA CONSOLA] BAJA: Legajo EMP-01 - Valeria Paz
```

> **Nota:** Crea o actualiza el archivo `auditoria_empleados.log` en el directorio de trabajo.