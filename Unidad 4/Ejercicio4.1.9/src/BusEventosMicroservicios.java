import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BusEventosMicroservicios {

    private final Map<String, List<SuscriptorEvento>> suscriptoresPorTipo = new ConcurrentHashMap<>();
    private final ExecutorService ejecutor = Executors.newCachedThreadPool();

    public void suscribir(String tipoEvento, SuscriptorEvento suscriptor) {
        if (tipoEvento == null || tipoEvento.isBlank() || suscriptor == null) {
            return;
        }
        suscriptoresPorTipo
                .computeIfAbsent(tipoEvento.trim(), k -> new CopyOnWriteArrayList<>())
                .add(suscriptor);
    }

    public void publicar(String tipoEvento, String payload) {
        if (tipoEvento == null || tipoEvento.isBlank()) {
            return;
        }
        List<SuscriptorEvento> oyentes = suscriptoresPorTipo.get(tipoEvento.trim());
        if (oyentes == null || oyentes.isEmpty()) {
            return;
        }
        EventoMicroservicio evento = new EventoMicroservicio(tipoEvento.trim(), payload);
        for (SuscriptorEvento oyente : oyentes) {
            ejecutor.submit(() -> {
                try {
                    oyente.manejarEvento(evento);
                } catch (Exception ex) {
                    System.err.println("[BusEventos] Error en oyente para " + evento.tipoEvento() + ": " + ex.getMessage());
                }
            });
        }
    }

    public void cerrar() {
        ejecutor.shutdown();
    }
}