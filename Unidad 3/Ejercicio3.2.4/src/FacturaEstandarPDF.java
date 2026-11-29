public class FacturaEstandarPDF implements GeneradorComprobanteVenta {

    private static final double IVA = 0.21;

    @Override
    public String generar(String numeroComprobante, String concepto, double subtotal) {
        double impuesto = subtotal * IVA;
        double total = subtotal + impuesto;
        return "=== FACTURA A (PDF) N° " + numeroComprobante + " ===\n"
                + "Concepto: " + concepto + "\n"
                + String.format("Subtotal: $%.2f | IVA (21%%): $%.2f | Total: $%.2f", subtotal, impuesto, total);
    }
}