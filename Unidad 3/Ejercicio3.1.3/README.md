# Ejercicio 3.1.3: Emisor de notificaciones (correo y SMS)

**Unidad 3** · Patrón: **Factory Method**

## Descripción

El emisor notifica a un usuario sin conocer el canal: la subclase decide qué notificación crear.

## Cómo está resuelto

- `EmisorNotificaciones` llama a `crearNotificacion()`, método abstracto.
- `EmisorCorreo` crea `NotificacionCorreo` y `EmisorSMS` crea `NotificacionSMS`.
- Agregar un canal nuevo requiere una clase nueva, sin tocar las existentes.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `EmisorCorreo` | Clase | extiende `EmisorNotificaciones` |
| `EmisorNotificaciones` | Clase abstracta | — |
| `EmisorSMS` | Clase | extiende `EmisorNotificaciones` |
| `Notificacion` | Interfaz | — |
| `NotificacionCorreo` | Clase | implementa `Notificacion` |
| `NotificacionSMS` | Clase | implementa `Notificacion` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.1.3/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[EMAIL] Para: sofia@ejemplo.com | Asunto: Alerta del sistema | Mensaje: Tu turno fue confirmado.
[SMS] Teléfono: +5492610000000 | Texto: Recordatorio: vencimiento hoy.
```