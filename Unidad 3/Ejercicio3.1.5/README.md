# Ejercicio 3.1.5: Reclutamiento de personajes de RPG

**Unidad 3** · Patrón: **Factory Method**

## Descripción

Cada fábrica recluta un tipo de personaje (guerrero, mago o arquero) con atributos y arma propios.

## Cómo está resuelto

- `FabricaPersonajes` expone `reclutarPersonaje(nombre)` y delega en el método abstracto `crearPersonaje(nombre)`.
- `FabricaGuerreros`, `FabricaMagos` y `FabricaArqueros` definen los atributos de cada clase.
- `Main` selecciona la fábrica con un `switch` según el tipo pedido.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `FabricaArqueros` | Clase | extiende `FabricaPersonajes` |
| `FabricaGuerreros` | Clase | extiende `FabricaPersonajes` |
| `FabricaMagos` | Clase | extiende `FabricaPersonajes` |
| `FabricaPersonajes` | Clase abstracta | — |
| `PersonajeRPG` | Clase | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.1.5/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Arquero] Lyra | HP: 115 | ATK: 26 | DEF: 12 | Arma: Arco Largo Compuesto
[Guerrero] Thorin | HP: 150 | ATK: 22 | DEF: 18 | Arma: Espada Bastarda
[Mago] Eldrin | HP: 90 | ATK: 32 | DEF: 8 | Arma: Báculo Arcano
```