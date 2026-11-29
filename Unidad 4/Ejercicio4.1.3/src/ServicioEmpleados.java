import java.util.ArrayList;
import java.util.List;

public class ServicioEmpleados {

    private final List<OyenteAuditoriaEmpleado> oyentes = new ArrayList<>();

    public void suscribirAuditor(OyenteAuditoriaEmpleado oyente) {
        if (oyente != null && !oyentes.contains(oyente)) {
            oyentes.add(oyente);
        }
    }

    public void desuscribirAuditor(OyenteAuditoriaEmpleado oyente) {
        oyentes.remove(oyente);
    }

    public void darAltaEmpleado(String legajo, String nombre) {
        notificar("ALTA", "Legajo " + legajo + " - " + nombre);
    }

    public void modificarEmpleado(String legajo, String cambio) {
        notificar("MODIFICACIÓN", "Legajo " + legajo + " (" + cambio + ")");
    }

    public void darBajaEmpleado(String legajo, String nombre) {
        notificar("BAJA", "Legajo " + legajo + " - " + nombre);
    }

    private void notificar(String operacion, String detalle) {
        for (OyenteAuditoriaEmpleado oyente : oyentes) {
            oyente.registrarEvento(operacion, detalle);
        }
    }
}