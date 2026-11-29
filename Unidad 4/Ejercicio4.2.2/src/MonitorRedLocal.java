import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MonitorRedLocal {

    private final List<ObservadorRed> observadores = new ArrayList<>();
    private EstadoRed estadoActual = EstadoRed.DESCONECTADO;

    public synchronized void suscribir(ObservadorRed observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public synchronized void desuscribir(ObservadorRed observador) {
        observadores.remove(observador);
    }

    public synchronized void cambiarEstado(EstadoRed nuevoEstado) {
        if (nuevoEstado == null || nuevoEstado == this.estadoActual) {
            return;
        }
        this.estadoActual = nuevoEstado;
        List<ObservadorRed> copia = Collections.unmodifiableList(new ArrayList<>(observadores));
        for (ObservadorRed obs : copia) {
            obs.onCambioEstadoRed(this.estadoActual);
        }
    }

    public synchronized EstadoRed getEstadoActual() {
        return estadoActual;
    }
}