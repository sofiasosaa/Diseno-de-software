# README — Ejercicio 2.1.8: Pasarela de pagos única e inyección por interfaz

**Unidad 2 · Patrón:** Singleton

## Descripción
Provee una única instancia de pasarela de pagos desacoplada mediante la interfaz `ProcesadorPagos`, permitiendo que distintos servicios procesen cobros y facilitando las pruebas unitarias con implementaciones simuladas.

## Cómo está resuelto
* `PasarelaPago` implementa la interfaz `ProcesadorPagos` con constructor privado y acceso mediante `getInstancia()`.
* `ServicioPedidos` y `ServicioSuscripciones` reciben `ProcesadorPagos` por constructor sin acoplarse directamente a la clase concreta.
* `PasarelaFalsa` permite probar los servicios de forma aislada sin ejecutar cobros reales.

## Clases
| Clase / Archivo | Tipo | Relación |
| :--- | :--- | :--- |
| `ProcesadorPagos` | Interfaz | Contrato de procesamiento de pagos |
| `PasarelaPago` | Clase | Implementación Singleton de `ProcesadorPagos` |
| `PasarelaFalsa` | Clase | Implementación simulada para pruebas |
| `ServicioPedidos` | Clase | Cliente que cobra pedidos |
| `ServicioSuscripciones` | Clase | Cliente que cobra suscripciones |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar
1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Unidad 2/Ejercicio2.1.8/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida
```text
Misma instancia de PasarelaPago: true
Cobro procesado en ServicioPedidos
Cobro procesado en ServicioSuscripciones