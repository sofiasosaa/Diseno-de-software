import java.util.ArrayDeque;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.LongAdder;

public class ColectorMetricas {

    // Límites de capacidad (protección de memoria)
    private static final int MAX_METRICAS = 1000;  // nombres distintos permitidos
    private static final int MAX_MUESTRAS = 100;   // muestras de latencia guardadas por métrica

    // Singleton con "holder": se crea la primera vez que se pide, sin synchronized global
    private static class Holder {
        private static final ColectorMetricas INSTANCIA = new ColectorMetricas();
    }

    // Estructuras internas encapsuladas
    private final ConcurrentHashMap<String, LongAdder> contadores = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Latencia> latencias = new ConcurrentHashMap<>();

    private ColectorMetricas() {
        System.out.println("Colector de métricas inicializado.");
    }

    public static ColectorMetricas getInstance() {
        return Holder.INSTANCIA;
    }

    // Incrementar un contador (LongAdder: casi sin bloqueos aunque haya muchos hilos)
    public void incrementar(String nombre) {
        LongAdder contador = contadores.get(nombre);
        if (contador == null) {
            if (contadores.size() >= MAX_METRICAS) {
                return; // umbral alcanzado: se ignoran métricas nuevas para no agotar memoria
            }
            contador = contadores.computeIfAbsent(nombre, k -> new LongAdder());
        }
        contador.increment();
    }

    // Registrar un tiempo de latencia en milisegundos
    public void registrarLatencia(String nombre, long milisegundos) {
        Latencia lat = latencias.get(nombre);
        if (lat == null) {
            if (latencias.size() >= MAX_METRICAS) {
                return;
            }
            lat = latencias.computeIfAbsent(nombre, k -> new Latencia());
        }
        lat.registrar(milisegundos);
    }

    // Exportar un resumen consolidado
    public String exportarResumen() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== RESUMEN DE METRICAS ===\n");

        sb.append("Contadores:\n");
        Map<String, LongAdder> ordenados = new TreeMap<>(contadores);
        for (Map.Entry<String, LongAdder> e : ordenados.entrySet()) {
            sb.append("  ").append(e.getKey()).append(" = ").append(e.getValue().sum()).append("\n");
        }

        sb.append("Latencias:\n");
        Map<String, Latencia> lats = new TreeMap<>(latencias);
        for (Map.Entry<String, Latencia> e : lats.entrySet()) {
            sb.append("  ").append(e.getKey()).append(": ").append(e.getValue().describir()).append("\n");
        }
        return sb.toString();
    }

    // Clase interna: el bloqueo es POR MÉTRICA, no global
    private static class Latencia {
        private long cantidad = 0;
        private long total = 0;
        private long maximo = 0;
        private final ArrayDeque<Long> muestras = new ArrayDeque<>();

        synchronized void registrar(long ms) {
            cantidad++;
            total += ms;
            if (ms > maximo) {
                maximo = ms;
            }
            muestras.addLast(ms);
            if (muestras.size() > MAX_MUESTRAS) {
                muestras.removeFirst(); // limpieza: se descarta la muestra más antigua
            }
        }

        synchronized String describir() {
            double promedio = cantidad == 0 ? 0 : (double) total / cantidad;
            return String.format(Locale.US, "n=%d, promedio=%.2f ms, max=%d ms, muestras retenidas=%d",
                    cantidad, promedio, maximo, muestras.size());
        }
    }
}