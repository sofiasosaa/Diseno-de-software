import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        AgendaConsultorios agenda = AgendaConsultorios.getInstancia();
        LocalDate fecha = LocalDate.of(2026, 12, 1);
        LocalTime horarioDisputado = LocalTime.of(10, 0);

        agenda.cargarHorariosDisponibles("Dra. Gómez", fecha,
                List.of(LocalTime.of(9, 30), horarioDisputado, LocalTime.of(10, 30)));

        int hilos = 24;
        ExecutorService pool = Executors.newFixedThreadPool(hilos);
        CountDownLatch inicio = new CountDownLatch(1);
        CountDownLatch fin = new CountDownLatch(hilos);
        AtomicInteger exitos = new AtomicInteger(0);

        for (int i = 1; i <= hilos; i++) {
            String paciente = "Paciente Ficticio #" + i;
            String canal = (i % 2 == 0) ? "Autoservicio" : "Recepción";
            pool.submit(() -> {
                try {
                    inicio.await();
                    if (AgendaConsultorios.getInstancia().reservarTurno(paciente + " (" + canal + ")",
                            "Dra. Gómez", fecha, horarioDisputado)) {
                        exitos.incrementAndGet();
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    fin.countDown();
                }
            });
        }

        inicio.countDown();
        fin.await();
        pool.shutdown();

        System.out.println("Reservas exitosas para las 10:00: " + exitos.get());
        System.out.println("Disponibles restantes: " + agenda.consultarHorariosDisponibles("Dra. Gómez", fecha));
        System.out.println("Turnos asignados: " + agenda.consultarTurnosAsignados());

        System.out.println("Cancelar turno inexistente (11:00): "
                + agenda.cancelarTurno("Dra. Gómez", fecha, LocalTime.of(11, 0)));
        System.out.println("Cancelar turno real (10:00): "
                + agenda.cancelarTurno("Dra. Gómez", fecha, horarioDisputado));
        System.out.println("Disponibles tras cancelar 10:00: "
                + agenda.consultarHorariosDisponibles("Dra. Gómez", fecha));
    }
}
