import java.time.LocalDate;
import java.time.LocalTime;

public class ReservaTurno {

    private final String profesional;
    private final LocalDate fecha;
    private final LocalTime horario;
    private final String paciente;

    public ReservaTurno(String profesional, LocalDate fecha, LocalTime horario, String paciente) {
        this.profesional = profesional;
        this.fecha = fecha;
        this.horario = horario;
        this.paciente = paciente;
    }

    public String getProfesional() {
        return profesional;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public String getPaciente() {
        return paciente;
    }

    @Override
    public String toString() {
        return fecha + " " + horario + " | Dr/a. " + profesional + " | Paciente: " + paciente;
    }
}