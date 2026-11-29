public class ComprobantePago {

    private final String medio;
    private final double montoBase;
    private final double montoFinal;
    private final String detalle;

    public ComprobantePago(String medio, double montoBase, double montoFinal, String detalle) {
        this.medio = medio;
        this.montoBase = montoBase;
        this.montoFinal = montoFinal;
        this.detalle = detalle;
    }

    @Override
    public String toString() {
        return "Comprobante [" + medio + "] Base: $" + montoBase
                + " | Final: $" + montoFinal + " | " + detalle;
    }
}
