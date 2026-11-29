# Ejercicio 3.2.2: Creador de conexiones a repositorios de archivos

**Unidad 3** · Patrón: **Factory Method**

## Descripción

Un gestor multimedia guarda y recupera archivos en el repositorio que se elige por preferencia (disco local o nube), sin conocer cuál es. Los repositorios simulan el almacenamiento en memoria.

## Cómo está resuelto

- `FabricaRepositorio` declara el método fábrica abstracto `crearRepositorio()`.
- `FabricaRepositorioLocal` y `FabricaRepositorioNube` devuelven `RepositorioDiscoLocal` o `RepositorioNube`, ambas implementaciones de `RepositorioArchivos`.
- `GestorMultimedia` recibe la fábrica por constructor, crea el repositorio una sola vez y trabaja solo con la interfaz `RepositorioArchivos`.
- `Main` elige la fábrica con un `switch` según la preferencia (`"LOCAL"` o `"NUBE"`); cualquier otro valor lanza `IllegalArgumentException`.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `FabricaRepositorio` | Clase abstracta | — |
| `FabricaRepositorioLocal` | Clase | extiende `FabricaRepositorio` |
| `FabricaRepositorioNube` | Clase | extiende `FabricaRepositorio` |
| `GestorMultimedia` | Clase | — |
| `RepositorioArchivos` | Interfaz | — |
| `RepositorioDiscoLocal` | Clase | implementa `RepositorioArchivos` |
| `RepositorioNube` | Clase | implementa `RepositorioArchivos` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.2.2/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.
4. Para probar el otro repositorio, cambiar `preferencia` entre `"NUBE"` y `"LOCAL"`.

## Salida

Con la preferencia `"NUBE"`:

```
[Nube (sa-east-1) -> s3://media-app-prod] Subido 'presentacion.mp4'
[Nube (sa-east-1) -> s3://media-app-prod] Descargado 'presentacion.mp4': Datos de video de prueba
```

Con la preferencia `"LOCAL"`:

```
[Disco Local -> C:/MediaApp/Archivos] Guardado 'presentacion.mp4' (24 bytes)
[Disco Local -> C:/MediaApp/Archivos] Recuperado 'presentacion.mp4': Datos de video de prueba
```