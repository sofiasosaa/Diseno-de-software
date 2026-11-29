# Ejercicio 3.2.3: Alertas de servidor (consola y archivo)

**Unidad 3** · Patrón: **Factory Method**

## Descripción

Un incidente se notifica por el canal que defina cada creador: por consola o registrado en un archivo de log.

## Cómo está resuelto

- `CreadorAlertas.notificarIncidente(...)` delega en `crearAlerta()`.
- `CreadorAlertaConsola` crea `AlertaConsola` y `CreadorAlertaArchivo` crea `AlertaArchivoLog`.
- La alerta de archivo escribe en `alertas_servidor.log`.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `AlertaArchivoLog` | Clase | implementa `AlertaServidor` |
| `AlertaConsola` | Clase | implementa `AlertaServidor` |
| `AlertaServidor` | Interfaz | — |
| `CreadorAlertaArchivo` | Clase | extiende `CreadorAlertas` |
| `CreadorAlertaConsola` | Clase | extiende `CreadorAlertas` |
| `CreadorAlertas` | Clase abstracta | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.2.3/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[CONSOLA SERVIDOR] ALERTA: CPU por encima del 90% en nodo-01
[LOG -> alertas_servidor.log] Registrada: Disco al 95% de capacidad en /var
```

> **Nota:** Crea o actualiza el archivo `alertas_servidor.log` en el directorio de trabajo.