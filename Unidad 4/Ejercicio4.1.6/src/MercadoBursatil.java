import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class MercadoBursatil {

    private final Map<String, Double> preciosActuales = new ConcurrentHashMap<>();
    private final List<ObservadorCotizacion> paneles = new CopyOnWriteArrayList<>();

    public void suscribir(ObservadorCotizacion panel) {
        if (panel != null && !paneles.contains(panel)) {
            paneles.add(panel);
        }
    }

    public void desuscribir(ObservadorCotizacion panel) {
        paneles.remove(panel);
    }

    public void actualizarCotizacion(String simbolo, double nuevoPrecio) {
        if (simbolo == null || simbolo.isBlank() || nuevoPrecio <= 0) {
            throw new IllegalArgumentException("Símbolo y precio positivo son obligatorios.");
        }
        String key = simbolo.trim().toUpperCase();
        double anterior = preciosActuales.getOrDefault(key, nuevoPrecio);
        preciosActuales.put(key, nuevoPrecio);

        double variacion = (anterior == nuevoPrecio && !preciosActuales.containsKey(key))
                ? 0.0
                : ((nuevoPrecio - anterior) / anterior) * 100.0;

        CotizacionAccion evento = new CotizacionAccion(key, anterior, nuevoPrecio, variacion);
        for (ObservadorCotizacion panel : paneles) {
            panel.onNuevaCotizacion(evento);
        }
    }
}