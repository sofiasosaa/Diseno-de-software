import java.time.LocalTime;

public class ParametrosHospital {

    private static ParametrosHospital instancia;
    private static int contadorCreaciones = 0;

    private String nombreHospital;
    private LocalTime horaApertura;
    private LocalTime horaCierre;
    private int duracionTurnoMinutos;

    private ParametrosHospital() {
        contadorCreaciones++;
        this.nombreHospital = "Hospital General";
        this.horaApertura = LocalTime.of(8, 0);
        this.horaCierre = LocalTime.of(20, 0);
        this.duracionTurnoMinutos = 30;
    }

    public static ParametrosHospital getInstancia() {
        if (instancia == null) {
            instancia = new ParametrosHospital();
        }
        return instancia;
    }

    public static int getCantidadInstanciasCreadas() {
        return contadorCreaciones;
    }

    public String getNombreHospital() {
        return nombreHospital;
    }

    public void setNombreHospital(String nombreHospital) {
        if (nombreHospital == null || nombreHospital.isBlank()) {
            throw new IllegalArgumentException("El nombre del hospital no puede estar vacío.");
        }
        this.nombreHospital = nombreHospital.trim();
    }

    public LocalTime getHoraApertura() {
        return horaApertura;
    }

    public LocalTime getHoraCierre() {
        return horaCierre;
    }

    public void configurarHorarioAtencion(LocalTime apertura, LocalTime cierre) {
        if (apertura == null || cierre == null || !cierre.isAfter(apertura)) {
            throw new IllegalArgumentException("El horario de cierre debe ser posterior al de apertura.");
        }
        this.horaApertura = apertura;
        this.horaCierre = cierre;
    }

    public int getDuracionTurnoMinutos() {
        return duracionTurnoMinutos;
    }

    public void setDuracionTurnoMinutos(int duracionTurnoMinutos) {
        if (duracionTurnoMinutos <= 0) {
            throw new IllegalArgumentException("La duración del turno debe ser positiva.");
        }
        this.duracionTurnoMinutos = duracionTurnoMinutos;
    }
}