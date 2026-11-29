# Ejercicio 4.2.10: Cumplimiento corporativo ante eventos de riesgo

**Unidad 4** · Patrón: **Observer**

## Descripción

Un monitor notifica una alteración de riesgo de una cuenta corporativa a tres entidades regulatorias y consolida el resultado en un informe de auditoría.

## Cómo está resuelto

- `EventoRiesgoCorporativo` es un `record` con cuenta, nivel anterior, nivel nuevo y detalle.
- `notificarAlteracion(...)` captura los fallos de cada entidad y devuelve un `InformeAuditoriaRiesgo`.
- El informe separa las entidades exitosas de las incidencias (en esta ejecución, análisis legal falla porque su servicio de dictamen está fuera de línea, simulado).

## Clases

| Clase | Tipo | Relación |
|---|---|---|
| `EntidadesRegulatorias` | Clase | — |
| `EventoRiesgoCorporativo` | Record | — |
| `InformeAuditoriaRiesgo` | Clase final | — |
| `MonitorCumplimientoCorporativo` | Clase | — |
| `ObservadorCumplimientoRiesgo` | Interfaz | — |
| `Main` | Clase | Programa de prueba |

## Cómo ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Abrir `Ejercicio4.2.10/src/Main.java`.
3. Ejecutar con el triángulo verde junto a `public class Main`.

## Salida

```
[PLD] Analizando flujos transfronterizos de cuenta CTA-CORP-409
[Regulador Internacional] Reporte de alerta emitido para CTA-CORP-409 (MODERADO -> CRITICO)
Auditoría cuenta CTA-CORP-409 | Exitosas: [PrevencionLavadoDinero, OrganismoReguladorInternacional] | Incidencias: [AnalisisLegal -> Servicio de dictamen legal temporalmente fuera de línea]
```