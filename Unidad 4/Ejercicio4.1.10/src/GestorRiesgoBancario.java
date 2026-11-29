import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class GestorRiesgoBancario {

    private final List<ObservadorRiesgoLegal> observadores = new CopyOnWriteArrayList<>();

    public void registrarObservador(ObservadorRiesgoLegal observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public ResultadoNotificacionRiesgo notificarCambioRiesgo(CambioPerfilRiesgo cambio) {
        if (cambio == null) {
            throw new IllegalArgumentException("El cambio de perfil de riesgo no puede ser nulo.");
        }
        List<String> exitosos = new ArrayList<>();
        List<String> incidencias = new ArrayList<>();

        for (ObservadorRiesgoLegal obs : observadores) {
            String nombre = obs.getNombreSubsitema();
            try {
                obs.evaluarCambioRiesgo(cambio);
                exitosos.add(nombre);
            } catch (Exception ex) {
                incidencias.add(nombre + ": " + ex.getMessage());
            }
        }
        return new ResultadoNotificacionRiesgo(cambio.clienteId(), exitosos, incidencias);
    }
}