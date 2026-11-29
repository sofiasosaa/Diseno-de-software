# README — Ejercicio 2.1.9: Colector centralizado de métricas de rendimiento

**Unidad 2 · Patrón:** Singleton

## Descripción
Recolecta y consolida métricas de latencia y contadores de ejecución desde distintos hilos o módulos de la aplicación en un único punto central.

## Cómo está resuelto
* Implementación mediante Initialization-on-demand holder idiom (clase interna estática `Holder`) que garantiza thread-safety sin costo de sincronización en cada lectura.
* Constructor privado y acceso global mediante `getInstancia()`.
* Registro seguro de latencias y estadísticas acumuladas.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `ColectorMetricas` | Clase | Singleton principal (con clases internas `Holder` y `Latencia`) |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.1.9/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de ColectorMetricas: true
Métricas registradas correctamente
Resumen de latencias consolidado