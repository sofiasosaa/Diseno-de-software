public class Main {
    public static void main(String[] args) throws InterruptedException {
        BusEventosMicroservicios bus = new BusEventosMicroservicios();

        bus.suscribir("UsuarioRegistrado", evento ->
                System.out.println("[ServicioEmail] Enviando bienvenida -> " + evento.payload()));

        bus.suscribir("UsuarioRegistrado", evento -> {
            throw new RuntimeException("Fallo simulado en servicio de analítica");
        });

        bus.suscribir("PagoAprobado", evento ->
                System.out.println("[ServicioFacturación] Generando factura -> " + evento.payload()));

        bus.publicar("UsuarioRegistrado", "{\"usuarioId\": 42, \"email\": \"cliente@mail.com\"}");
        bus.publicar("PagoAprobado", "{\"ordenId\": \"ORD-900\", \"total\": 35000}");

        Thread.sleep(500);
        bus.cerrar();
    }
}