# README — Ejercicio 2.1.6: Gestor global de temas visuales

**Unidad 2 · Patrón:** Singleton

## Descripción
Mantiene el tema visual activo de la aplicación (claro, oscuro u otros perfiles) sincronizado para todas las pantallas y componentes.

## Cómo está resuelto
* Constructor privado con tema predeterminado inicializado una sola vez.
* Acceso global mediante `getInstancia()` para leer o cambiar el tema activo.
* Cualquier componente que consulta el gestor refleja inmediatamente el cambio de tema.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `GestorTemas` | Clase | Singleton principal |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.1.6/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de GestorTemas: true
Tema inicial: Claro
Tema actualizado: Oscuro