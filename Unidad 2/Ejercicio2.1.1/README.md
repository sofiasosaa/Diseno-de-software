**Unidad 2 · Patrón:** Singleton

## Descripción
Carga los parámetros de configuración una sola vez y los deja disponibles para consulta desde cualquier punto de la aplicación.

## Cómo está resuelto
* Constructor privado y acceso global mediante `getInstancia()`.
* Inicialización diferida con doble verificación (`volatile` + `synchronized`).
* Los parámetros se guardan en un mapa inmutable (`Collections.unmodifiableMap`) para evitar modificaciones externas.
* Métodos de consulta para leer claves de configuración (con soporte para valor por defecto).

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `ConfiguracionAplicacion` | Clase | Singleton principal |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.1.1/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida esperada
```text
Misma instancia: true
Nombre de app: SistemaModular
Entorno: produccion
Puerto: 8080