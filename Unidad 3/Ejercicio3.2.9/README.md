# Ejercicio 3.2.9: Sensores ambientales por tipo de bus

**Unidad 3** · Patrón: **Factory Method**

## Descripción

Un centro de telemetría registra una fábrica por tipo de bus (I2C, ModBus o SPI) e inicializa cada sensor con su configuración.

## Cómo está resuelto

- `registrarFabrica(...)` y `inicializarSensor(...)` trabajan con un `ConcurrentHashMap` de fábricas.
- `ConfiguracionBusSensor` lleva el identificador del bus, la dirección y la velocidad.
- Las fábricas validan la configuración y lanzan `ExcepcionHardwareSensor` si es inválida (por ejemplo, un registro ModBus menor o igual a 0).
- `getMetricasIniciales()` devuelve un mapa no modificable con el estado inicial de cada sensor.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `CentroTelemetriaAmbiental` | Clase | — |
| `ConfiguracionBusSensor` | Clase | — |
| `ExcepcionHardwareSensor` | Clase | extiende `RuntimeException` |
| `FabricaSensorAmbiental` | Interfaz | — |
| `FabricaSensorI2C` | Clase | implementa `FabricaSensorAmbiental` |
| `FabricaSensorModBus` | Clase | implementa `FabricaSensorAmbiental` |
| `FabricaSensorSPI` | Clase | implementa `FabricaSensorAmbiental` |
| `SensorAmbiental` | Interfaz | — |
| `SensorI2C` | Clase | implementa `SensorAmbiental` |
| `SensorModBus` | Clase | implementa `SensorAmbiental` |
| `SensorSPI` | Clase | implementa `SensorAmbiental` |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.2.9/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
Métricas registradas: {MODBUS=ONLINE | Puerto=COM3 | Reg=0x10 | TempInicial=24.6°C, I2C=ONLINE | Bus=i2c-1 | Addr=0x48 | TempInicial=22.1°C}
```