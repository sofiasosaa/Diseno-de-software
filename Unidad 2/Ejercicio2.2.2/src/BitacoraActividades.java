import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BitacoraActividades {

    private static BitacoraActividades instancia;
    private final List<EventoActividad> eventos;

    private BitacoraActividades() {
        this.eventos = new ArrayList<>();
    }

    public static BitacoraActividades getInstancia() {
        if (instancia == null) {
            instancia = new BitacoraActividades();
        }
        return instancia;
    }

    public void registrar(LocalDate fecha, LocalTime hora, String sector, String descripcion) {
        eventos.add(new EventoActividad(fecha, hora, sector, descripcion));
    }

    public List<EventoActividad> obtenerHistorial() {
        return Collections.unmodifiableList(eventos);
    }

    public List<EventoActividad> filtrarPorSector(String sector) {
        if (sector == null || sector.isBlank()) {
            return List.of();
        }
        String buscado = sector.trim().toLowerCase();
        List<EventoActividad> filtrados = new ArrayList<>();
        for (EventoActividad evento : eventos) {
            if (evento.getSector().toLowerCase().equals(buscado)) {
                filtrados.add(evento);
            }
        }
        return Collections.unmodifiableList(filtrados);
    }

    public int totalEventos() {
        return eventos.size();
    }
}