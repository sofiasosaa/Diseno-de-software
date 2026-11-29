# Ejercicio 4.2.1: Botón interactivo con oyentes de clic

**Unidad 4** · Patrón: **Observer**

## Descripción

Un botón notifica sus clics a todos los oyentes registrados; los oyentes se escriben como referencias a método y lambdas.

## Cómo está resuelto

- `OyenteClic` es una interfaz funcional que recibe la etiqueta del botón y el número de clic.
- `VentanaPrincipal::manejarClicGuardar` y una lambda de analítica se suscriben al mismo botón.
- `simularClic()` incrementa el contador y notifica a todos.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `BotonInteractivo` | Clase | — |
| `OyenteClic` | Interfaz | — |
| `VentanaPrincipal` | Clase | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.2.1/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Editor de Notas] Acción ejecutada por 'Guardar' (clic #1)
[Analytics] Pulsación registrada en 'Guardar' (1)
[Editor de Notas] Acción ejecutada por 'Guardar' (clic #2)
[Analytics] Pulsación registrada en 'Guardar' (2)
```