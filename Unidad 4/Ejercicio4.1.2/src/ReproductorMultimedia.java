import java.util.ArrayList;
import java.util.List;

public class ReproductorMultimedia {

    private final List<ObservadorReproductor> vistas = new ArrayList<>();
    private String cancionActual = "Sin pista";
    private EstadoReproduccion estado = EstadoReproduccion.DETENIDO;

    public void registrarVista(ObservadorReproductor vista) {
        if (vista != null && !vistas.contains(vista)) {
            vistas.add(vista);
        }
    }

    public void quitarVista(ObservadorReproductor vista) {
        vistas.remove(vista);
    }

    public void reproducirCancion(String cancion) {
        if (cancion != null && !cancion.isBlank()) {
            this.cancionActual = cancion.trim();
        }
        this.estado = EstadoReproduccion.REPRODUCIENDO;
        notificarVistas();
    }

    public void pausar() {
        if (this.estado == EstadoReproduccion.REPRODUCIENDO) {
            this.estado = EstadoReproduccion.PAUSADO;
            notificarVistas();
        }
    }

    public void detener() {
        this.estado = EstadoReproduccion.DETENIDO;
        notificarVistas();
    }

    private void notificarVistas() {
        List<ObservadorReproductor> copiaSegura = new ArrayList<>(vistas);
        for (ObservadorReproductor vista : copiaSegura) {
            vista.onCambioEstado(cancionActual, estado);
        }
    }
}