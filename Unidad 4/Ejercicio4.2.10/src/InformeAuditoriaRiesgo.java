import java.util.Collections;
import java.util.List;

public final class InformeAuditoriaRiesgo {

    private final String cuentaId;
    private final List<String> entidadesNotificadas;
    private final List<String> incidenciasReportadas;

    public InformeAuditoriaRiesgo(String cuentaId, List<String> entidadesNotificadas, List<String> incidenciasReportadas) {
        this.cuentaId = cuentaId;
        this.entidadesNotificadas = Collections.unmodifiableList(List.copyOf(entidadesNotificadas));
        this.incidenciasReportadas = Collections.unmodifiableList(List.copyOf(incidenciasReportadas));
    }

    public String getCuentaId() {
        return cuentaId;
    }

    public List<String> getEntidadesNotificadas() {
        return entidadesNotificadas;
    }

    public List<String> getIncidenciasReportadas() {
        return incidenciasReportadas;
    }

    @Override
    public String toString() {
        return "Auditoría cuenta " + cuentaId
                + " | Exitosas: " + entidadesNotificadas
                + " | Incidencias: " + incidenciasReportadas;
    }
}