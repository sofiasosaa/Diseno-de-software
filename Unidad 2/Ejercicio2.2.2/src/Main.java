import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        BitacoraActividades registro = BitacoraActividades.getInstancia();

        registro.registrar(LocalDate.of(2026, 11, 28), LocalTime.of(9, 15),
                "Préstamos", "Préstamo del libro 'Clean Code' al socio #102");
        registro.registrar(LocalDate.of(2026, 11, 28), LocalTime.of(9, 40),
                "Atención a Socios", "Alta de socio #105");
        registro.registrar(LocalDate.of(2026, 11, 28), LocalTime.of(10, 5),
                "Devoluciones", "Devolución sin demora del socio #88");
        registro.registrar(LocalDate.of(2026, 11, 28), LocalTime.of(10, 20),
                "Préstamos", "Préstamo de 'Domain-Driven Design' al socio #105");

        System.out.println("Total de eventos registrados: " + registro.totalEventos());
        System.out.println("--- Historial completo ---");
        for (EventoActividad e : registro.obtenerHistorial()) {
            System.out.println(e);
        }

        System.out.println("--- Eventos de Préstamos ---");
        for (EventoActividad e : registro.filtrarPorSector("Préstamos")) {
            System.out.println(e);
        }
    }
}