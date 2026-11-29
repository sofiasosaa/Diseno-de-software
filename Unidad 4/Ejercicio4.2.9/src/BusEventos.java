import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class BusEventos {

    // Índice por tipo de alerta: cada tipo tiene su propia lista de observadores
    private final Map<TipoAlerta, List<ObservadorAlerta>> suscriptores = new ConcurrentHashMap<>();

    // Hilos que ejecutan a los observadores (despacho asíncrono)
    private final ExecutorService ejecutor = Executors.newFixedThreadPool(4);

    public void suscribir(TipoAlerta tipo, ObservadorAlerta observador) {
        suscriptores.computeIfAbsent(tipo, t -> new CopyOnWriteArrayList<>()).add(observador);
    }

    public void cancelar(TipoAlerta tipo, ObservadorAlerta observador) {
        List<ObservadorAlerta> lista = suscriptores.get(tipo);
        if (lista != null) {
            lista.remove(observador);
        }
    }

    // Publica el evento SOLO a los observadores de su tipo. Devuelve cuántos recibirán el evento.
    public int publicar(EventoAlerta evento) {
        List<ObservadorAlerta> lista = suscriptores.get(evento.tipo());
        if (lista == null || lista.isEmpty()) {
            return 0;
        }
        for (ObservadorAlerta obs : lista) {
            ejecutor.submit(() -> {
                try {
                    obs.alRecibir(evento);
                } catch (Exception e) {
                    // Un observador que falla no afecta a los demás
                    System.out.println("[BUS] Observador falló: " + e.getMessage());
                }
            });
        }
        return lista.size();
    }

    // Espera a que terminen las notificaciones pendientes y cierra el bus
    public void cerrar() throws InterruptedException {
        ejecutor.shutdown();
        ejecutor.awaitTermination(5, TimeUnit.SECONDS);
    }
}