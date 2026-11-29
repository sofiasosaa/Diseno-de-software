# Ejercicio 3.1.7: Componentes de interfaz según el tema

**Unidad 3** · Patrón: **Abstract Factory**

## Descripción

Cada fábrica produce una familia coherente de componentes (botón y campo de texto) para un tema: oscuro de escritorio o minimalista móvil.

## Cómo está resuelto

- `FabricaComponentesUI` declara `crearBoton(...)` y `crearCampoTexto(...)`.
- `FabricaTemaOscuroEscritorio` y `FabricaTemaMinimalMovil` crean los componentes de su familia, que nunca se mezclan.
- `montarPantalla(...)` arma la pantalla usando solo las interfaces `BotonUI` y `CampoTextoUI`.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `BotonMinimalMovil` | Clase | implementa `BotonUI` |
| `BotonOscuroEscritorio` | Clase | implementa `BotonUI` |
| `BotonUI` | Interfaz | — |
| `CampoMinimalMovil` | Clase | implementa `CampoTextoUI` |
| `CampoOscuroEscritorio` | Clase | implementa `CampoTextoUI` |
| `CampoTextoUI` | Interfaz | — |
| `FabricaComponentesUI` | Clase abstracta | — |
| `FabricaTemaMinimalMovil` | Clase | extiende `FabricaComponentesUI` |
| `FabricaTemaOscuroEscritorio` | Clase | extiende `FabricaComponentesUI` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.1.7/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Desktop Dark Button: 'Guardar' | bg=#1E1E1E fg=#FFFFFF]
[Desktop Dark Input: placeholder='Buscar archivo...' | border=#444]
Escribiendo en campo oscuro de escritorio: reporte_2026
Click en botón oscuro de escritorio 'Guardar'

[Mobile Minimal PillButton: 'Enviar' | flat shadow=none]
[Mobile Minimal UnderlineInput: placeholder='Ingresar código']
Teclado móvil ingresó: 9842
Tap en botón minimalista móvil 'Enviar'
```