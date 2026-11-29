# README — Ejercicio 2.2.1: Configuración centralizada de biblioteca

**Unidad 2 · Patrón:** Singleton

## Descripción
Centraliza los parámetros generales de la biblioteca para que módulos de consultas y préstamos lean la misma configuración compartida.

## Cómo está resuelto
* Constructor privado y punto de acceso global mediante `getInstancia()`.
* Almacenamiento interno de propiedades de configuración en una única instancia.
* Consulta de valores desde distintos módulos sin duplicar parámetros.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `ConfiguracionBiblioteca` | Clase | Singleton principal |
| `ModuloConsultas` | Clase | Módulo consumidor de configuración |
| `ModuloPrestamos` | Clase | Módulo consumidor de configuración |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.2.1/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de ConfiguracionBiblioteca: true
Parámetros cargados y consultados correctamente