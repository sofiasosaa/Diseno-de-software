# Ejercicio 3.1.9: Telemetría IoT con fábricas por protocolo

**Unidad 3** · Patrón: **Factory Method**

## Descripción

Un gestor registra una fábrica por protocolo (MQTT, HTTP o CoAP) y crea el conector que corresponde según la configuración del canal.

## Cómo está resuelto

- `registrarFabrica(protocolo, fabrica)` guarda las fábricas en un `ConcurrentHashMap`.
- `inicializarCanal(...)` busca la fábrica, crea el conector y guarda sus métricas iniciales.
- Si no hay fábrica para el protocolo, lanza `ExcepcionInicializacionIoT`.
- Las métricas iniciales se exponen como mapa no modificable.

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `ConectorCoAP` | Clase | implementa `ConectorTelemetria` |
| `ConectorHTTP` | Clase | implementa `ConectorTelemetria` |
| `ConectorMQTT` | Clase | implementa `ConectorTelemetria` |
| `ConectorTelemetria` | Interfaz | — |
| `ConfiguracionCanalIoT` | Clase | — |
| `ExcepcionInicializacionIoT` | Clase | extiende `RuntimeException` |
| `FabricaCoAP` | Clase | implementa `FabricaConectorIoT` |
| `FabricaConectorIoT` | Interfaz | — |
| `FabricaHTTP` | Clase | implementa `FabricaConectorIoT` |
| `FabricaMQTT` | Clase | implementa `FabricaConectorIoT` |
| `GestorTelemetriaIoT` | Clase | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio3.1.9/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[MQTT -> mqtts://broker.planta.local:8883] Publicado: {"temp": 68.4, "unidad": "C"}
[CoAP UDP -> coap://sensor-04.local:5683] Payload: {"vibracion": "normal"}
Métricas iniciales: {MQTT=INICIALIZADO -> CONECTADO | Broker=mqtts://broker.planta.local:8883 | Reconexiones=0, COAP=INICIALIZADO -> LISTO | URI=coap://sensor-04.local:5683 | Reconexiones=0}
```