# Ejercicio 4.2.5: Sensor fotoeléctrico y actuadores

**Unidad 4** · Patrón: **Observer**

## Descripción

Un sensor de luminosidad informa sus lecturas a las persianas motorizadas y a las luces interiores, que reaccionan según la luz recibida.

## Cómo está resuelto

- `ActuadorLuzSolar` es la interfaz de los observadores.
- `PersianasMotorizadas` cierra o abre las persianas y `AtenuadorLucesInteriores` ajusta la intensidad.
- `SensorFotoelectrico` se crea con un identificador y una luminosidad inicial (500 lux).

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `ActuadorLuzSolar` | Interfaz | — |
| `AtenuadorLucesInteriores` | Clase | implementa `ActuadorLuzSolar` |
| `PersianasMotorizadas` | Clase | implementa `ActuadorLuzSolar` |
| `SensorFotoelectrico` | Clase | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.2.5/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[LUX-SUR-01] Luminosidad reportada: 1200 lux
  [Persianas] Sol intenso (1200 lux): cerrando persianas al 80%.
  [Luces Interiores] Ajustando intensidad al 20%

[LUX-SUR-01] Luminosidad reportada: 150 lux
  [Persianas] Luz moderada (150 lux): abriendo persianas.
  [Luces Interiores] Ajustando intensidad al 100%
```