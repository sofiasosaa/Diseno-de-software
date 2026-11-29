# README — Ejercicio 2.1.4: Servicio de caché en memoria

**Unidad 2 · Patrón:** Singleton

## Descripción
Administra una caché única compartida en memoria para almacenar y recuperar datos frecuentes sin duplicar almacenamiento ni realizar consultas repetitivas.

## Cómo está resuelto
* Constructor privado y punto de acceso global `getInstancia()`.
* Almacenamiento interno clave-valor protegido para acceso seguro desde distintos puntos del sistema.
* Operaciones para guardar, consultar, invalidar y limpiar entradas de caché.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `CacheService` | Clase | Singleton principal |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.1.4/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de CacheService: true
Valor recuperado de caché: DatosUsuario_01
Entrada eliminada correctamente