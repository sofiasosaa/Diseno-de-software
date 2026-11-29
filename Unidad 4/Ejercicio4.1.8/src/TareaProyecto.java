import java.util.ArrayList;
import java.util.List;

public class TareaProyecto {

    private final String titulo;
    private EstadoTarea estado;
    private final List<ObservadorTarea> observadores = new ArrayList<>();

    public TareaProyecto(String titulo) {
        this.titulo = titulo;
        this.estado = EstadoTarea.PENDIENTE;
    }

    public void agregarObservador(ObservadorTarea observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void quitarObservador(ObservadorTarea observador) {
        observadores.remove(observador);
    }

    public void cambiarEstado(EstadoTarea nuevoEstado) {
        if (nuevoEstado == null || nuevoEstado == this.estado) {
            return;
        }
        EstadoTarea anterior = this.estado;
        this.estado = nuevoEstado;
        for (ObservadorTarea obs : observadores) {
            obs.onCambioEstadoTarea(titulo, anterior, nuevoEstado);
        }
    }
}