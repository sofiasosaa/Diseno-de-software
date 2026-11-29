import java.util.Collections;
import java.util.List;

public final class ResultadoNotificacionRiesgo {

    private final String clienteId;
    private final List<String> notificadosExitosos;
    private final List<String> incidencias;

    public ResultadoNotificacionRiesgo(String clienteId, List<String> notificadosExitosos, List<String> incidencias) {
        this.clienteId = clienteId;
        this.notificadosExitosos = Collections.unmodifiableList(List.copyOf(notificadosExitosos));
        this.incidencias = Collections.unmodifiableList(List.copyOf(incidencias));
    }

    public String getClienteId() {
        return clienteId;
    }

    public List<String> getNotificadosExitosos() {
        return notificadosExitosos;
    }

    public List<String> getIncidencias() {
        return incidencias;
    }

    @Override
    public String toString() {
        return "Resultado cliente " + clienteId
                + " | Exitosos: " + notificadosExitosos
                + " | Incidencias: " + incidencias;
    }
}