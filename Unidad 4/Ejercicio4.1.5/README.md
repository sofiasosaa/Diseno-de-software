# Ejercicio 4.1.5: Sensor de humo con varios receptores

**Unidad 4** · Patrón: **Observer**

## Descripción

Cada sensor de humo avisa a los sistemas de seguridad suscritos a él: central de alarmas, rociadores y conserjería.

## Cómo está resuelto

- Cada `SensorHumo` tiene su propia lista de `ReceptorIncendio`.
- El sensor del piso 2 notifica a los tres receptores; el del subsuelo solo a la central y a conserjería.
- `dispararAlarmaHumo()` notifica a los suscritos de ese sensor.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `CentralAlarmas` | Clase | implementa `ReceptorIncendio` |
| `ReceptorIncendio` | Interfaz | — |
| `SensorHumo` | Clase | — |
| `ServicioConserjeria` | Clase | implementa `ReceptorIncendio` |
| `SistemaRociadores` | Clase | implementa `ReceptorIncendio` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.1.5/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
⚠ Humo detectado por HUM-P2-01 en Piso 2 - Ala Norte
[CENTRAL ALARMAS] Sirena activada y aviso a bomberos por HUM-P2-01 en Piso 2 - Ala Norte
[ROCIADORES] Abriendo válvulas de aspersión en zona: Piso 2 - Ala Norte
[CONSERJERÍA] Desbloqueando puertas de evacuación cerca de Piso 2 - Ala Norte

⚠ Humo detectado por HUM-SS-02 en Subsuelo - Estacionamiento
[CENTRAL ALARMAS] Sirena activada y aviso a bomberos por HUM-SS-02 en Subsuelo - Estacionamiento
[CONSERJERÍA] Desbloqueando puertas de evacuación cerca de Subsuelo - Estacionamiento
```