# README — Ejercicio 2.2.6: Parámetros centralizados de hospital

**Unidad 2 · Patrón:** Singleton

## Descripción
Centraliza los parámetros operativos del hospital para que los módulos de recepción y consultorios trabajen sobre los mismos valores.

## Cómo está resuelto
* Constructor privado y acceso global único mediante `getInstancia()`.
* Almacenamiento y consulta unificada de parámetros hospitalarios en `ParametrosHospital`.
* Lectura sincronizada desde `ModuloRecepcionHospital` y `ModuloConsultoriosHospital`.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `ParametrosHospital` | Clase | Singleton principal |
| `ModuloRecepcionHospital` | Clase | Módulo de recepción |
| `ModuloConsultoriosHospital` | Clase | Módulo de consultorios |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.2.6/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de ParametrosHospital: true
Parámetros hospitalarios consultados correctamente