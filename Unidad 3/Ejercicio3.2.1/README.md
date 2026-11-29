# Ejercicio 3.2.1: Registro de perfiles de usuario

**Unidad 3** · Patrón: **Factory Method**

## Descripción

Al registrar un usuario se crea el perfil que corresponde a su rol (estudiante o docente), con sus permisos.

## Cómo está resuelto

- `CreadorPerfil.registrarUsuario(...)` usa el método abstracto `crearPerfil(nombre)`.
- `CreadorPerfilEstudiante` y `CreadorPerfilDocente` devuelven `PerfilEstudiante` o `PerfilDocente`.
- Cada perfil define sus propios permisos.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `CreadorPerfil` | Clase abstracta | — |
| `CreadorPerfilDocente` | Clase | extiende `CreadorPerfil` |
| `CreadorPerfilEstudiante` | Clase | extiende `CreadorPerfil` |
| `PerfilDocente` | Clase | implementa `PerfilUsuario` |
| `PerfilEstudiante` | Clase | implementa `PerfilUsuario` |
| `PerfilUsuario` | Interfaz | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.2.1/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
Usuario: Lucía Fernández | Rol: Estudiante | Permisos: [VER_CURSOS, SUBIR_TAREAS, COMENTAR_FORO]
Usuario: Ing. Martín Gómez | Rol: Docente | Permisos: [CREAR_CURSOS, CALIFICAR_ENTREGAS, PUBLICAR_ANUNCIOS, COMENTAR_FORO]
```