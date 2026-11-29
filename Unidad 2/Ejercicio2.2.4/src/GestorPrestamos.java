import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestorPrestamos {

    private static GestorPrestamos instancia;
    private final Map<String, RegistroPrestamo> prestamoActivoPorEjemplar;
    private final List<RegistroPrestamo> historial;

    private GestorPrestamos() {
        this.prestamoActivoPorEjemplar = new HashMap<>();
        this.historial = new ArrayList<>();
    }

    public static GestorPrestamos getInstancia() {
        if (instancia == null) {
            instancia = new GestorPrestamos();
        }
        return instancia;
    }

    public boolean registrarPrestamo(String idEjemplar, String socio, LocalDate fecha) {
        if (idEjemplar == null || idEjemplar.isBlank() || socio == null || socio.isBlank() || fecha == null) {
            return false;
        }
        String ej = idEjemplar.trim();
        if (prestamoActivoPorEjemplar.containsKey(ej)) {
            return false;
        }
        RegistroPrestamo prestamo = new RegistroPrestamo(ej, socio.trim(), fecha);
        prestamoActivoPorEjemplar.put(ej, prestamo);
        historial.add(prestamo);
        return true;
    }

    public boolean registrarDevolucion(String idEjemplar, LocalDate fechaDevolucion) {
        if (idEjemplar == null || idEjemplar.isBlank() || fechaDevolucion == null) {
            return false;
        }
        RegistroPrestamo activo = prestamoActivoPorEjemplar.remove(idEjemplar.trim());
        if (activo == null) {
            return false;
        }
        activo.marcarDevuelto(fechaDevolucion);
        return true;
    }

    public List<RegistroPrestamo> consultarPrestamosActivosDeSocio(String socio) {
        if (socio == null || socio.isBlank()) {
            return List.of();
        }
        String buscado = socio.trim();
        List<RegistroPrestamo> activos = new ArrayList<>();
        for (RegistroPrestamo p : prestamoActivoPorEjemplar.values()) {
            if (p.getSocio().equals(buscado) && p.estaActivo()) {
                activos.add(p);
            }
        }
        return Collections.unmodifiableList(activos);
    }
}