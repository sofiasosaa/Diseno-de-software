public class ServicioSuscripciones {

    private final ProcesadorPagos procesador;

    public ServicioSuscripciones(ProcesadorPagos procesador) {
        this.procesador = procesador;
    }

    public void suscribir(String cliente, double cuota) {
        boolean ok = procesador.pagar(cliente, cuota);
        System.out.println("Suscripción de " + cliente + ": " + (ok ? "ACTIVADA" : "FALLIDA"));
    }
}