# Ejercicio 3.1.1: Editor de documentos (texto plano y enriquecido)

**Unidad 3** · Patrón: **Factory Method**

## Descripción

Un editor abre y muestra documentos sin saber de qué tipo son: cada editor concreto decide qué documento crear.

## Cómo está resuelto

- `EditorDocumentos` define `mostrarDocumento(...)` y delega la creación en el método abstracto `crearDocumento(...)`.
- `EditorTextoPlano` y `EditorEnriquecido` implementan ese método y devuelven su propio tipo de documento.
- El código cliente trabaja siempre con la interfaz `Documento`.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `Documento` | Interfaz | — |
| `DocumentoEnriquecido` | Clase | implementa `Documento` |
| `DocumentoTextoPlano` | Clase | implementa `Documento` |
| `EditorDocumentos` | Clase abstracta | — |
| `EditorEnriquecido` | Clase | extiende `EditorDocumentos` |
| `EditorTextoPlano` | Clase | extiende `EditorDocumentos` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.1.1/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
Abriendo documento de texto plano (.txt)...
[TXT] Hola mundo desde texto plano.
Abriendo documento enriquecido con estilos (.rtf/.docx)...
<h1>Informe</h1><p>Texto con formato enriquecido.</p>
```