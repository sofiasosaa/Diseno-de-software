# Ejercicio 3.2.10: Títulos de propiedad electrónicos notariales

**Unidad 3** · Patrón: **Factory Method + Singleton**

## Descripción

Una fábrica central emite títulos de propiedad electrónicos de dos jurisdicciones (Mendoza y CABA), con firma digital, incluso con emisión concurrente.

## Cómo está resuelto

- `FabricaTitulosNotariales` es un Singleton con doble verificación (`volatile` + `synchronized`).
- `ContextoNotarial` lleva la jurisdicción, el titular, la matrícula y los datos propios de cada registro.
- `EmisorTituloMendoza` y `EmisorTituloCABA` implementan `EmisorTituloPropiedad` y firman con `MessageDigest`.
- Se emiten cuatro títulos de CABA desde un pool de hilos.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `ContextoNotarial` | Clase final | — |
| `EmisorTituloCABA` | Clase | implementa `EmisorTituloPropiedad` |
| `EmisorTituloMendoza` | Clase | implementa `EmisorTituloPropiedad` |
| `EmisorTituloPropiedad` | Interfaz | — |
| `FabricaTitulosNotariales` | Clase final | — |
| `TituloPropiedadElectronico` | Clase final | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.2.10/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[AR-MZA] Código Notarial: MDZ-REG-FR-2026-99 | Firma: 9f446e37cc51d2c31b083e52
<TituloPropiedadJurisdiccion="AR-MZA"><Titular>Sofía Sosa</Titular><DNI_CUIT>27-38900111-4</DNI_CUIT><Matricula>MAT-88421</Matricula><FolioReal>FR-2026-99</FolioReal><Escribano>ESC-14</Es...
Emitido -> CABA-RPI-PART-502
Emitido -> CABA-RPI-PART-503
Emitido -> CABA-RPI-PART-504
Emitido -> CABA-RPI-PART-501
```

> **Nota:** El orden de las líneas `Emitido -> ...` cambia entre ejecuciones.