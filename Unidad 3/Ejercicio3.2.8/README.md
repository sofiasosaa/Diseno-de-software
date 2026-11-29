# Ejercicio 3.2.8: Importadores de datos (CSV, XML y JSON)

**Unidad 3** · Patrón: **Factory Method**

## Descripción

Un procesador de importación recibe el creador del formato deseado y ejecuta la importación sin conocer el formato.

## Cómo está resuelto

- `CreadorImportador` declara `crearImportador()`; hay un creador para CSV, XML y JSON.
- `ProcesadorImportacion` recibe el creador por constructor y trabaja con la interfaz `ImportadorDatos`.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `CreadorImportador` | Clase abstracta | — |
| `CreadorImportadorCSV` | Clase | extiende `CreadorImportador` |
| `CreadorImportadorJSON` | Clase | extiende `CreadorImportador` |
| `CreadorImportadorXML` | Clase | extiende `CreadorImportador` |
| `ImportadorCSV` | Clase | implementa `ImportadorDatos` |
| `ImportadorDatos` | Interfaz | — |
| `ImportadorJSON` | Clase | implementa `ImportadorDatos` |
| `ImportadorXML` | Clase | implementa `ImportadorDatos` |
| `ProcesadorImportacion` | Clase | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.2.8/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[CSV] 101
[CSV] Ana
[CSV] Activo
[XML] SensorA
[JSON] id: 5, estado: ok
```