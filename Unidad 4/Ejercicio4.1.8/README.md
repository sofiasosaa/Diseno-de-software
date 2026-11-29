# Ejercicio 4.1.8: Seguimiento de estado de tareas

**Unidad 4** · Patrón: **Observer**

## Descripción

Una tarea de proyecto notifica sus cambios de estado a un notificador de correo y a un módulo de estadísticas.

## Cómo está resuelto

- `EstadoTarea` es un `enum` con los estados de la tarea.
- `cambiarEstado(...)` notifica a los `ObservadorTarea` con el estado anterior y el nuevo.
- `ModuloEstadisticasProyecto` cuenta los eventos recibidos.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `EstadoTarea` | Enum | — |
| `ModuloEstadisticasProyecto` | Clase | implementa `ObservadorTarea` |
| `NotificadorCorreoTarea` | Clase | implementa `ObservadorTarea` |
| `ObservadorTarea` | Interfaz | — |
| `TareaProyecto` | Clase | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.1.8/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Correo] Tarea 'Diseñar API de pagos' pasó de PENDIENTE a EN_PROGRESO
[Estadísticas] Evento #1 registrado para 'Diseñar API de pagos' (EN_PROGRESO)
[Correo] Tarea 'Diseñar API de pagos' pasó de EN_PROGRESO a COMPLETADA
[Estadísticas] Evento #2 registrado para 'Diseñar API de pagos' (COMPLETADA)
```