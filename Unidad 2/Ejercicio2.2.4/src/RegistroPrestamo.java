import java.time.LocalDate;

public class RegistroPrestamo {

    private final String idEjemplar;
    private final String socio;
    private final LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public RegistroPrestamo(String idEjemplar, String socio, LocalDate fechaPrestamo) {
        this.idEjemplar = idEjemplar;
        this.socio = socio;
        this.fechaPrestamo = fechaPrestamo;
    }

    public String getIdEjemplar() {
        return idEjemplar;
    }

    public String getSocio() {
        return socio;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public boolean estaActivo() {
        return fechaDevolucion == null;
    }

    void marcarDevuelto(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    @Override
    public String toString() {
        return "Ejemplar " + idEjemplar + " | Socio: " + socio + " | Desde: " + fechaPrestamo;
    }
}