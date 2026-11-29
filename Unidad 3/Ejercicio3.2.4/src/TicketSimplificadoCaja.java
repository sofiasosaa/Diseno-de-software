public class TicketSimplificadoCaja implements GeneradorComprobanteVenta {

    private static final double RECARGO_CAJA = 0.05;

    @Override
    public String generar(String numeroComprobante, String concepto, double subtotal) {
        double adicional = subtotal * RECARGO_CAJA;
        double total = subtotal + adicional;
        return "*** TICKET SIMPLIFICADO #" + numeroComprobante + " ***\n"
                + concepto + "\n"
                + String.format("Neto: $%.2f | Recargo Caja (5%%): $%.2f | A pagar: $%.2f", subtotal, adicional, total);
    }
}