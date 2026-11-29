# Ejercicio 3.1.8: Servicio de respaldo con distintos compresores

**Unidad 3** · Patrón: **Factory Method**

## Descripción

El servicio de respaldo comprime una ruta con el formato elegido (ZIP, TAR o GZ) sin conocer la implementación.

## Cómo está resuelto

- `CreadorCompresor` declara `crearCompresor()`; `CreadorZIP`, `CreadorTAR` y `CreadorGZ` lo implementan.
- `ServicioRespaldo` recibe el creador por constructor y trabaja con la interfaz `CompresorArchivo`.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `CompresorArchivo` | Interfaz | — |
| `CompresorGZ` | Clase | implementa `CompresorArchivo` |
| `CompresorTAR` | Clase | implementa `CompresorArchivo` |
| `CompresorZIP` | Clase | implementa `CompresorArchivo` |
| `CreadorCompresor` | Clase abstracta | — |
| `CreadorGZ` | Clase | extiende `CreadorCompresor` |
| `CreadorTAR` | Clase | extiende `CreadorCompresor` |
| `CreadorZIP` | Clase | extiende `CreadorCompresor` |
| `ServicioRespaldo` | Clase | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.1.8/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
Respaldo generado: /var/log/syslog.zip
Respaldo generado: /opt/backups/db.tar
Respaldo generado: /etc/nginx/nginx.conf.gz
```