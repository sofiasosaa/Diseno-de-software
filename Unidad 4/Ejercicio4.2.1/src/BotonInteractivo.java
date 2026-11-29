import java.util.ArrayList;
import java.util.List;

public class BotonInteractivo {

    private final String etiqueta;
    private final List<OyenteClic> oyentes = new ArrayList<>();
    private int clicsAcumulados = 0;

    public BotonInteractivo(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public void suscribir(OyenteClic oyente) {
        if (oyente != null && !oyentes.contains(oyente)) {
            oyentes.add(oyente);
        }
    }

    public void desuscribir(OyenteClic oyente) {
        oyentes.remove(oyente);
    }

    public void simularClic() {
        clicsAcumulados++;
        for (OyenteClic oyente : new ArrayList<>(oyentes)) {
            oyente.alHacerClic(etiqueta, clicsAcumulados);
        }
    }
}