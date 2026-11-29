public interface GeneradorComprobanteVenta {
    String generar(String numeroComprobante, String concepto, double subtotal);
}