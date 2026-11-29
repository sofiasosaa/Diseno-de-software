import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class MesaCambioDivisas {

    private final Map<String, Double> cotizacionesActuales = new ConcurrentHashMap<>();
    private final List<ObservadorDivisa> paneles = new CopyOnWriteArrayList<>();

    public void suscribir(ObservadorDivisa panel) {
        if (panel != null && !paneles.contains(panel)) {
            paneles.add(panel);
        }
    }

    public void desuscribir(ObservadorDivisa panel) {
        paneles.remove(panel);
    }

    public void registrarCotizacion(String divisa, double nuevoValor) {
        if (divisa == null || divisa.isBlank() || nuevoValor <= 0) {
            throw new IllegalArgumentException("Divisa y valor positivo son obligatorios.");
        }
        String codigo = divisa.trim().toUpperCase();
        Double previo = cotizacionesActuales.put(codigo, nuevoValor);
        double anterior = (previo != null) ? previo : nuevoValor;
        double diffPorcentaje = (previo != null && anterior > 0)
                ? ((nuevoValor - anterior) / anterior) * 100.0
                : 0.0;

        CotizacionDivisa evento = new CotizacionDivisa(codigo, anterior, nuevoValor, diffPorcentaje);
        for (ObservadorDivisa panel : paneles) {
            panel.onActualizacionDivisa(evento);
        }
    }
}