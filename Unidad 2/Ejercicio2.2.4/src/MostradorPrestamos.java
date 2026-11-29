import java.time.LocalDate;

public class MostradorPrestamos {

    private final String nombreMostrador;
    private final GestorPrestamos gestor = GestorPrestamos.getInstancia();

    public MostradorPrestamos(String nombreMostrador) {
        this.nombreMostrador = nombreMostrador;
    }

    public void prestar(String idEjemplar, String socio, LocalDate fecha) {
        boolean ok = gestor.registrarPrestamo(idEjemplar, socio, fecha);
        System.out.println("[" + nombreMostrador + "] Préstamo " + idEjemplar
                + " a " + socio + " -> " + (ok ? "APROBADO" : "RECHAZADO (ya prestado)"));
    }

    public void devolver(String idEjemplar, LocalDate fecha) {
        boolean ok = gestor.registrarDevolucion(idEjemplar, fecha);
        System.out.println("[" + nombreMostrador + "] Devolución " + idEjemplar
                + " -> " + (ok ? "REGISTRADA" : "RECHAZADA (sin préstamo activo)"));
    }
}