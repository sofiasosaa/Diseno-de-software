# Ejercicio 4.1.10: Notificación de riesgo bancario a cumplimiento

**Unidad 4** · Patrón: **Observer**

## Descripción

Un cambio en el perfil de riesgo de un cliente se notifica a tres subsistemas de cumplimiento; si uno falla, los demás igual reciben el aviso.

## Cómo está resuelto

- `CambioPerfilRiesgo` es un `record` con el cliente, nivel anterior, nivel nuevo y motivo.
- `notificarCambioRiesgo(...)` captura las excepciones de cada observador y devuelve un `ResultadoNotificacionRiesgo`.
- El resultado separa los subsistemas exitosos de las incidencias (en esta ejecución, prevención de lavado falla por un timeout simulado).

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `CambioPerfilRiesgo` | Record | — |
| `GestorRiesgoBancario` | Clase | — |
| `ObservadorRiesgoLegal` | Interfaz | — |
| `ResultadoNotificacionRiesgo` | Clase final | — |
| `SubsistemasCumplimiento` | Clase | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.1.10/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[Cumplimiento Legal] Revisión de KYC para CLI-7788 (MEDIO -> ALTO)
[Reportes Regulatorios] Generando reporte de auditoría para CLI-7788
Resultado cliente CLI-7788 | Exitosos: [CumplimientoLegal, ReportesRegulatorios] | Incidencias: [PrevencionLavadoActivos: Timeout al consultar lista restrictiva externa]
```