# README — Ejercicio 2.1.2: Gestor de conexión a base de datos

**Unidad 2 · Patrón:** Singleton

## Descripción
Centraliza el acceso a una única conexión compartida a base de datos para evitar abrir múltiples conexiones innecesarias desde distintos módulos.

## Cómo está resuelto
* Constructor privado que inicializa el estado de conexión una única vez.
* Acceso centralizado mediante el método estático `getInstancia()`.
* Garantía de unicidad frente a llamadas concurrentes mediante sincronización.
* Métodos para abrir, consultar estado y cerrar la conexión compartida.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `GestorConexionDB` | Clase | Singleton principal |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.1.2/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de conexión: true
Estado de conexión: Conectado a base de datos principal