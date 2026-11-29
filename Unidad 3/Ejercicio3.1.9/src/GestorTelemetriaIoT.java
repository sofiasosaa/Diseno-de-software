import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class GestorTelemetriaIoT {

    private final Map<String, FabricaConectorIoT> fabricasPorProtocolo = new ConcurrentHashMap<>();
    private final Map<String, String> metricasIniciales = new ConcurrentHashMap<>();

    public void registrarFabrica(String protocolo, FabricaConectorIoT fabrica) {
        if (protocolo == null || protocolo.isBlank() || fabrica == null) {
            throw new IllegalArgumentException("Protocolo y fábrica son obligatorios.");
        }
        fabricasPorProtocolo.put(protocolo.trim().toUpperCase(), fabrica);
    }

    public ConectorTelemetria inicializarCanal(String protocolo, ConfiguracionCanalIoT config) {
        if (protocolo == null || protocolo.isBlank()) {
            throw new IllegalArgumentException("Debe indicar un protocolo.");
        }
        String key = protocolo.trim().toUpperCase();
        FabricaConectorIoT fabrica = fabricasPorProtocolo.get(key);
        if (fabrica == null) {
            throw new ExcepcionInicializacionIoT("No hay fábrica registrada para el protocolo: " + key);
        }
        ConectorTelemetria conector = fabrica.crearConector(config);
        metricasIniciales.put(key, "INICIALIZADO -> " + conector.estadoOperativo());
        return conector;
    }

    public Map<String, String> obtenerMetricasIniciales() {
        return Collections.unmodifiableMap(metricasIniciales);
    }
}