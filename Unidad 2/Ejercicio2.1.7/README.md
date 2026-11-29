# README — Ejercicio 2.1.7: Cola centralizada de impresión

**Unidad 2 · Patrón:** Singleton

## Descripción
Gestiona una única cola FIFO de documentos pendientes de impresión para garantizar el orden de llegada desde distintos módulos.

## Cómo está resuelto
* Constructor privado y acceso global mediante `getInstancia()`.
* Cola interna sincronizada para encolar y despachar objetos `Documento` sin pérdida de datos.
* Métodos para agregar trabajos, procesar el siguiente documento y consultar pendientes.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `ColaImpresion` | Clase | Singleton principal |
| `Documento` | Clase | Modelo de documento a imprimir |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.1.7/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de ColaImpresion: true
Documento encolado: Informe_Final.pdf
Imprimiendo: Informe_Final.pdf
