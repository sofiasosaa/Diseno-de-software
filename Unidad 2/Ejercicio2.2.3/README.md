# README — Ejercicio 2.2.3: Catálogo compartido de libros

**Unidad 2 · Patrón:** Singleton

## Descripción
Mantiene un catálogo único de libros disponible para pantallas de consulta y de personal sin inconsistencias de stock o títulos.

## Cómo está resuelto
* Constructor privado y acceso global mediante `getInstancia()`.
* Administración centralizada de objetos `Libro` en el catálogo.
* Acceso sincronizado desde pantallas de consulta y de personal.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `CatalogoLibros` | Clase | Singleton principal |
| `Libro` | Clase | Modelo de libro del catálogo |
| `PantallaConsulta` | Clase | Vista de consulta de libros |
| `PantallaPersonal` | Clase | Vista de gestión del personal |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.2.3/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de CatalogoLibros: true
Libros consultados y gestionados desde el catálogo