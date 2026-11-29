import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        int cantidadSolicitudes = 35;
        ExecutorService pool = Executors.newFixedThreadPool(10);
        CountDownLatch inicio = new CountDownLatch(1);
        CountDownLatch fin = new CountDownLatch(cantidadSolicitudes);
        AtomicInteger exitosas = new AtomicInteger(0);

        for (int i = 1; i <= cantidadSolicitudes; i++) {
            String socio = "SOCIO-" + i;
            pool.submit(() -> {
                try {
                    inicio.await();
                    ControlSalaLectura sala = ControlSalaLectura.getInstancia();
                    if (sala.reservarLugar(socio)) {
                        exitosas.incrementAndGet();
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

        ControlSalaLectura sala = ControlSalaLectura.getInstancia();
        System.out.println("Reservas exitosas: " + exitosas.get());
        System.out.println("Reservas activas: " + sala.getReservasActivas().size());
        System.out.println("Lugares disponibles: " + sala.getLugaresDisponibles());

        System.out.println("Cancelar SOCIO-1: " + sala.cancelarReserva("SOCIO-1"));
        System.out.println("Cancelar SOCIO-INEXISTENTE: " + sala.cancelarReserva("SOCIO-999"));
        System.out.println("Lugares disponibles tras cancelaciones: " + sala.getLugaresDisponibles());
        System.out.println("Activas: " + new ArrayList<>(sala.getReservasActivas()));
    }
}