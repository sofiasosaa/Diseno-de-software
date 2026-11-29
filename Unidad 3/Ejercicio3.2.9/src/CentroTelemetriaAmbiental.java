import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CentroTelemetriaAmbiental {

    private final Map<String, FabricaSensorAmbiental> fabricas = new ConcurrentHashMap<>();
    private final Map<String, String> metricasIniciales = new ConcurrentHashMap<>();

    public void registrarFabrica(String protocolo, FabricaSensorAmbiental fabrica) {
        if (protocolo == null || protocolo.isBlank() || fabrica == null) {
            throw new IllegalArgumentException("Protocolo y fábrica son obligatorios.");
        }
        fabricas.put(protocolo.trim().toUpperCase(), fabrica);
    }

    public SensorAmbiental inicializarSensor(String protocolo, ConfiguracionBusSensor config) {
        String key = protocolo.trim().toUpperCase();
        FabricaSensorAmbiental fabrica = fabricas.get(key);
        if (fabrica == null) {
            throw new ExcepcionHardwareSensor("Protocolo de sensor no registrado: " + key);
        }
        SensorAmbiental sensor = fabrica.crearSensor(config);
        metricasIniciales.put(key, sensor.estadoCanal() + " | TempInicial=" + sensor.leerTemperatura() + "°C");
        return sensor;
    }

    public Map<String, String> getMetricasIniciales() {
        return Collections.unmodifiableMap(metricasIniciales);
    }
}