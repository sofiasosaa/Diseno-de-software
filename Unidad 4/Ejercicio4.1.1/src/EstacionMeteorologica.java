import java.util.ArrayList;
import java.util.List;

public class EstacionMeteorologica {

    private final List<ObservadorTemperatura> observadores = new ArrayList<>();
    private double temperaturaActual;

    public void suscribir(ObservadorTemperatura observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void desuscribir(ObservadorTemperatura observador) {
        observadores.remove(observador);
    }

    public void setTemperatura(double nuevaTemperatura) {
        this.temperaturaActual = nuevaTemperatura;
        notificarObservadores();
    }

    public double getTemperaturaActual() {
        return temperaturaActual;
    }

    private void notificarObservadores() {
        for (ObservadorTemperatura obs : observadores) {
            obs.actualizarTemperatura(temperaturaActual);
        }
    }
}