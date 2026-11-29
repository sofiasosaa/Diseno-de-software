public class Main {
    public static void main(String[] args) throws InterruptedException {

        BusEventos bus = new BusEventos();

        ObservadorAlerta monitor = e -> System.out.println("[Monitor] Recibió: " + e);
        ObservadorAlerta autoescalado = e -> System.out.println("[Autoescalado] Agregando servidor por: " + e.cuerpo());
        ObservadorAlerta defectuoso = e -> { throw new RuntimeException("fallo simulado en el oyente"); };
        ObservadorAlerta limpieza = e -> System.out.println("[Memoria] Liberando caché por: " + e.cuerpo());

        bus.suscribir(TipoAlerta.CPU_ALTA, monitor);
        bus.suscribir(TipoAlerta.CPU_ALTA, autoescalado);
        bus.suscribir(TipoAlerta.CPU_ALTA, defectuoso);
        bus.suscribir(TipoAlerta.MEMORIA_INSUFICIENTE, limpieza);

        // Cada evento llega solo a los suscritos a su tipo
        int n1 = bus.publicar(new EventoAlerta(TipoAlerta.CPU_ALTA, 3, "CPU al 90% en nodo-1"));
        int n2 = bus.publicar(new EventoAlerta(TipoAlerta.MEMORIA_INSUFICIENTE, 4, "Memoria libre bajo 5% en nodo-2"));
        int n3 = bus.publicar(new EventoAlerta(TipoAlerta.FALLO_DISCO, 5, "Disco /dev/sda1 no responde"));

        System.out.println("Observadores notificados -> CPU: " + n1 + ", Memoria: " + n2 + ", Disco: " + n3);

        // Cancelar una suscripción y volver a publicar
        bus.cancelar(TipoAlerta.CPU_ALTA, autoescalado);
        int n4 = bus.publicar(new EventoAlerta(TipoAlerta.CPU_ALTA, 3, "CPU al 95% en nodo-3"));
        System.out.println("Observadores notificados tras cancelar -> CPU: " + n4);

        bus.cerrar();
    }
}