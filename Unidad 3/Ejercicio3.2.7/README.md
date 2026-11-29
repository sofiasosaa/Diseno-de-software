# Ejercicio 3.2.7: Componentes de interfaz para escritorio y móvil

**Unidad 3** · Patrón: **Abstract Factory**

## Descripción

Dos fábricas producen familias de componentes (botón y etiqueta) con el tamaño y el estilo propios de escritorio o de móvil.

## Cómo está resuelto

- `FabricaUI` declara `crearBoton(...)` y `crearEtiqueta(...)`.
- `FabricaUIEscritorio` y `FabricaUIMovil` crean componentes de una misma plataforma.
- `renderizarVista(...)` usa solo las interfaces `BotonMinimal` y `EtiquetaMinimal`.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `BotonEscritorioMinimal` | Clase | implementa `BotonMinimal` |
| `BotonMinimal` | Interfaz | — |
| `BotonMovilMinimal` | Clase | implementa `BotonMinimal` |
| `EtiquetaEscritorioMinimal` | Clase | implementa `EtiquetaMinimal` |
| `EtiquetaMinimal` | Interfaz | — |
| `EtiquetaMovilMinimal` | Clase | implementa `EtiquetaMinimal` |
| `FabricaUI` | Clase abstracta | — |
| `FabricaUIEscritorio` | Clase | extiende `FabricaUI` |
| `FabricaUIMovil` | Clase | extiende `FabricaUI` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.2.7/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Escritorio Label 14pt] Panel Principal
[Escritorio Botón 140x36px] 'Aceptar'
Etiqueta de escritorio actualizada a: Panel Actualizado
Evento click de escritorio en botón 'Aceptar'

[Móvil Label 16sp] Inicio
[Móvil Botón 280x48dp] 'Continuar'
Etiqueta móvil actualizada a: Perfil Móvil
Evento touch en botón móvil 'Continuar'
```