# Ejercicio 3.2.5: Generación de enemigos de un videojuego

**Unidad 3** · Patrón: **Factory Method**

## Descripción

Cada fábrica genera un tipo de enemigo (soldado raso o dron de combate) escalado según el nivel de dificultad.

## Cómo está resuelto

- `FabricaEnemigos` declara `crearEnemigo()` y cada fábrica concreta lo implementa.
- `FabricaSoldadoRaso` y `FabricaDronCombate` reciben el nivel de dificultad por constructor.
- `Main` elige la fábrica con un `switch` según el tipo solicitado.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `EnemigoAccion` | Clase | — |
| `FabricaDronCombate` | Clase | extiende `FabricaEnemigos` |
| `FabricaEnemigos` | Clase abstracta | — |
| `FabricaSoldadoRaso` | Clase | extiende `FabricaEnemigos` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.2.5/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
Enemigo: Dron de Combate | Salud: 130 | Daño: 44 | Velocidad: 8.2 | Táctica: Patrulla aérea y ataque de flanqueo rápido
Enemigo: Soldado Raso | Salud: 200 | Daño: 30 | Velocidad: 4.5 | Táctica: Avance por cobertura y fuego de supresión
```