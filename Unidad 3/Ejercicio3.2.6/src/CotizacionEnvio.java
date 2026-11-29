public class CotizacionEnvio {

    private final String transportista;
    private final double costoTotal;
    private final int diasEstimados;

    public CotizacionEnvio(String transportista, double costoTotal, int diasEstimados) {
        this.transportista = transportista;
        this.costoTotal = costoTotal;
        this.diasEstimados = diasEstimados;
    }

    @Override
    public String toString() {
        return String.format("[%s] Costo total: $%.2f | Entrega estimada: %d día(s)",
                transportista, costoTotal, diasEstimados);
    }
}