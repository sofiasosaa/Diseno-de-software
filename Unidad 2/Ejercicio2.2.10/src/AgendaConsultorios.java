import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AgendaConsultorios {

    private static volatile AgendaConsultorios instancia;
    private final Map<String, Set<LocalTime>> horariosLibresPorAgenda;
    private final Map<String, ReservaTurno> turnosAsignados;

    private AgendaConsultorios() {
        this.horariosLibresPorAgenda = new LinkedHashMap<>();
        this.turnosAsignados = new LinkedHashMap<>();
    }

    public static AgendaConsultorios getInstancia() {
        if (instancia == null) {
            synchronized (AgendaConsultorios.class) {
                if (instancia == null) {
                    instancia = new AgendaConsultorios();
                }
            }
        }
        return instancia;
    }

    private String claveAgenda(String profesional, LocalDate fecha) {
        return profesional.trim().toLowerCase() + "|" + fecha;
    }

    private String claveTurno(String profesional, LocalDate fecha, LocalTime horario) {
        return claveAgenda(profesional, fecha) + "|" + horario;
    }

    public synchronized void cargarHorariosDisponibles(String profesional, LocalDate fecha, List<LocalTime> horarios) {
        if (profesional == null || profesional.isBlank() || fecha == null || horarios == null) {
            throw new IllegalArgumentException("Datos de agenda inválidos.");
        }
        Set<LocalTime> libres = horariosLibresPorAgenda.computeIfAbsent(
                claveAgenda(profesional, fecha), k -> new LinkedHashSet<>());
        for (LocalTime h : horarios) {
            if (h != null && !turnosAsignados.containsKey(claveTurno(profesional, fecha, h))) {
                libres.add(h);
            }
        }
    }

    public synchronized boolean reservarTurno(String paciente, String profesional, LocalDate fecha, LocalTime horario) {
        if (paciente == null || paciente.isBlank() || profesional == null || profesional.isBlank()
                || fecha == null || horario == null) {
            return false;
        }
        String kAgenda = claveAgenda(profesional, fecha);
        String kTurno = claveTurno(profesional, fecha, horario);

        Set<LocalTime> libres = horariosLibresPorAgenda.get(kAgenda);
        if (libres == null || !libres.contains(horario) || turnosAsignados.containsKey(kTurno)) {
            return false;
        }

        libres.remove(horario);
        turnosAsignados.put(kTurno, new ReservaTurno(profesional.trim(), fecha, horario, paciente.trim()));
        return true;
    }

    public synchronized boolean cancelarTurno(String profesional, LocalDate fecha, LocalTime horario) {
        if (profesional == null || profesional.isBlank() || fecha == null || horario == null) {
            return false;
        }
        String kTurno = claveTurno(profesional, fecha, horario);
        ReservaTurno eliminado = turnosAsignados.remove(kTurno);
        if (eliminado == null) {
            return false;
        }
        Set<LocalTime> libres = horariosLibresPorAgenda.computeIfAbsent(
                claveAgenda(profesional, fecha), k -> new LinkedHashSet<>());
        libres.add(horario);
        return true;
    }

    public synchronized List<LocalTime> consultarHorariosDisponibles(String profesional, LocalDate fecha) {
        Set<LocalTime> libres = horariosLibresPorAgenda.get(claveAgenda(profesional, fecha));
        if (libres == null) {
            return List.of();
        }
        return Collections.unmodifiableList(new ArrayList<>(libres));
    }

    public synchronized List<ReservaTurno> consultarTurnosAsignados() {
        return Collections.unmodifiableList(new ArrayList<>(turnosAsignados.values()));
    }
}