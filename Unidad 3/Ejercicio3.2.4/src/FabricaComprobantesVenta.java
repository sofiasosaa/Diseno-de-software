public abstract class FabricaComprobantesVenta {

    public final GeneradorComprobanteVenta crearGeneradorValidado(double subtotal) {
        if (subtotal <= 0) {
            throw new IllegalArgumentException("El subtotal debe ser mayor que cero para emitir un comprobante.");
        }
        return crearGenerador();
    }

    public final String emitirComprobante(String numero, String concepto, double subtotal) {
        GeneradorComprobanteVenta generador = crearGeneradorValidado(subtotal);
        return generador.generar(numero, concepto, subtotal);
    }

    protected abstract GeneradorComprobanteVenta crearGenerador();
}