import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

public class ControlSalaLectura {

    public static final int CAPACIDAD_MAXIMA = 10;

    private static volatile ControlSalaLectura instancia;
    private final Set<String> sociosConReserva;

    private ControlSalaLectura() {
        this.sociosConReserva = new LinkedHashSet<>();
    }

    public static ControlSalaLectura getInstancia() {
        if (instancia == null) {
            synchronized (ControlSalaLectura.class) {
                if (instancia == null) {
                    instancia = new ControlSalaLectura();
                }
            }
        }
        return instancia;
    }

    public synchronized boolean reservarLugar(String idSocio) {
        if (idSocio == null || idSocio.isBlank()) {
            return false;
        }
        String socio = idSocio.trim();
        if (sociosConReserva.size() >= CAPACIDAD_MAXIMA) {
            return false;
        }
        return sociosConReserva.add(socio);
    }

    public synchronized boolean cancelarReserva(String idSocio) {
        if (idSocio == null || idSocio.isBlank()) {
            return false;
        }
        return sociosConReserva.remove(idSocio.trim());
    }

    public synchronized int getLugaresDisponibles() {
        return CAPACIDAD_MAXIMA - sociosConReserva.size();
    }

    public synchronized Set<String> getReservasActivas() {
        return Collections.unmodifiableSet(new LinkedHashSet<>(sociosConReserva));
    }
}