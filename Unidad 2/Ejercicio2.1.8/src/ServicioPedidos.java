public class ServicioPedidos {

    private final ProcesadorPagos procesador;

    public ServicioPedidos(ProcesadorPagos procesador) {
        this.procesador = procesador;
    }

    public void realizarPedido(String cliente, double monto) {
        boolean ok = procesador.pagar(cliente, monto);
        System.out.println("Pedido de " + cliente + ": " + (ok ? "APROBADO" : "RECHAZADO"));
    }
}