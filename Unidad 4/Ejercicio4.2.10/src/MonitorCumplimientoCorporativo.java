import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class MonitorCumplimientoCorporativo {

    private final List<ObservadorCumplimientoRiesgo> observadores = new CopyOnWriteArrayList<>();

    public void registrarEntidad(ObservadorCumplimientoRiesgo observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public InformeAuditoriaRiesgo notificarAlteracion(EventoRiesgoCorporativo evento) {
        if (evento == null) {
            throw new IllegalArgumentException("El evento de riesgo corporativo no puede ser nulo.");
        }
        List<String> exitosas = new ArrayList<>();
        List<String> incidencias = new ArrayList<>();

        for (ObservadorCumplimientoRiesgo obs : observadores) {
            String entidad = obs.getNombreEntidad();
            try {
                obs.procesarAlteracionRiesgo(evento);
                exitosas.add(entidad);
            } catch (Exception ex) {
                incidencias.add(entidad + " -> " + ex.getMessage());
            }
        }
        return new InformeAuditoriaRiesgo(evento.cuentaId(), exitosas, incidencias);
    }
}