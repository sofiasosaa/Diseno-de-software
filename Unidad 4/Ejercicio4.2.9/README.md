# Ejercicio 4.2.9: Motor asíncrono de eventos para monitoreo de servidores

**Unidad 4** · Patrón: **Observer**

## Descripción

Un bus de eventos central recibe alertas (CPU alta, memoria insuficiente, fallo de disco) y las despacha solo a los observadores suscritos a ese tipo, de forma asíncrona.

## Cómo está resuelto

- `BusEventos` indexa los observadores por `TipoAlerta` en un `ConcurrentHashMap` de `CopyOnWriteArrayList`.
- `publicar(...)` envía el evento solo a los suscritos a su tipo y devuelve cuántos serán notificados.
- Cada observador corre en un `ExecutorService` con `try/catch`: uno defectuoso no interrumpe a los demás.
- `cancelar(...)` quita una suscripción; `EventoAlerta` es un `record` con tipo, severidad y cuerpo.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `BusEventos` | Clase | — |
| `EventoAlerta` | Record | — |
| `ObservadorAlerta` | Interfaz | — |
| `TipoAlerta` | Enum | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.2.9/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Autoescalado] Agregando servidor por: CPU al 90% en nodo-1
[BUS] Observador falló: fallo simulado en el oyente
[Memoria] Liberando caché por: Memoria libre bajo 5% en nodo-2
Observadores notificados -> CPU: 3, Memoria: 1, Disco: 0
[Monitor] Recibió: [CPU_ALTA | severidad 3] CPU al 95% en nodo-3
[BUS] Observador falló: fallo simulado en el oyente
[Monitor] Recibió: [CPU_ALTA | severidad 3] CPU al 90% en nodo-1
Observadores notificados tras cancelar -> CPU: 2
```

> **Nota:** Las líneas de los observadores pueden salir en distinto orden porque corren en hilos; las líneas `Observadores notificados` son siempre iguales.