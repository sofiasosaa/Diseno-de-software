import java.util.ArrayList;
import java.util.List;

public class MarcadorJuego {

    private final List<ObservadorPuntuacion> observadores = new ArrayList<>();
    private int puntuacion = 0;

    public void suscribir(ObservadorPuntuacion observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void desuscribir(ObservadorPuntuacion observador) {
        observadores.remove(observador);
    }

    public void sumarPuntos(int puntos, String motivo) {
        if (puntos <= 0) {
            throw new IllegalArgumentException("Los puntos sumados deben ser positivos.");
        }
        this.puntuacion += puntos;
        notificar(motivo);
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    private void notificar(String motivo) {
        for (ObservadorPuntuacion obs : new ArrayList<>(observadores)) {
            obs.onPuntuacionCambiada(puntuacion, motivo);
        }
    }
}