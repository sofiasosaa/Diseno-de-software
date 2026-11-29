# README — Ejercicio 2.2.9: Cola centralizada de impresión hospitalaria

**Unidad 2 · Patrón:** Singleton

## Descripción
Administra una única cola de trabajos de impresión para órdenes, recetas o informes evitando colisiones entre puestos de trabajo.

## Cómo está resuelto
* Constructor privado y acceso global mediante `getInstancia()`.
* Encolado y despacho ordenado de instancias de `DocumentoImpresion` en `ColaImpresion`.
* Consulta y procesamiento de documentos pendientes desde `Main`.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `ColaImpresion` | Clase | Singleton principal |
| `DocumentoImpresion` | Clase | Modelo de documento a imprimir |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.2.9/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de ColaImpresion: true
Documento enviado a impresión correctamente.