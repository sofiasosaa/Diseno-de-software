# Ejercicio 3.1.2: Proveedor de conexión a base de datos

**Unidad 3** · Patrón: **Factory Method**

## Descripción

El motor de base de datos se elige por configuración y cada proveedor sabe crear su conexión (PostgreSQL o SQLite).

## Cómo está resuelto

- `ProveedorConexion` declara el método fábrica `crearConexion()`.
- `ProveedorPostgreSQL` y `ProveedorSQLite` devuelven la implementación de `ConexionBaseDatos` que corresponde.
- `Main` elige el proveedor con un `switch` según el motor configurado.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `ConexionBaseDatos` | Interfaz | — |
| `ConexionPostgreSQL` | Clase | implementa `ConexionBaseDatos` |
| `ConexionSQLite` | Clase | implementa `ConexionBaseDatos` |
| `ProveedorConexion` | Clase abstracta | — |
| `ProveedorPostgreSQL` | Clase | extiende `ProveedorConexion` |
| `ProveedorSQLite` | Clase | extiende `ProveedorConexion` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.1.2/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[PostgreSQL -> localhost:5432/gestion_db] Resultado de 'SELECT 1': OK
Cerrando conexión PostgreSQL en localhost:5432
```