# Ejercicio 4.1.9: Bus de eventos para microservicios

**Unidad 4** · Patrón: **Observer**

## Descripción

Los microservicios se suscriben a tipos de evento por nombre y se notifican de forma asíncrona; un servicio que falla no afecta a los demás.

## Cómo está resuelto

- Los suscriptores se indexan por tipo de evento en un `ConcurrentHashMap` de `CopyOnWriteArrayList`.
- Cada notificación corre en un `ExecutorService` dentro de un `try/catch`, así un oyente defectuoso no interrumpe al resto.
- `EventoMicroservicio` es un `record` con tipo y contenido; `cerrar()` apaga el ejecutor.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `BusEventosMicroservicios` | Clase | — |
| `EventoMicroservicio` | Record | — |
| `SuscriptorEvento` | Interfaz | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.1.9/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[ServicioEmail] Enviando bienvenida -> {"usuarioId": 42, "email": "cliente@mail.com"}
[ServicioFacturación] Generando factura -> {"ordenId": "ORD-900", "total": 35000}
[BusEventos] Error en oyente para UsuarioRegistrado: Fallo simulado en servicio de analítica
```

> **Nota:** Las líneas pueden salir en distinto orden porque los suscriptores corren en hilos.