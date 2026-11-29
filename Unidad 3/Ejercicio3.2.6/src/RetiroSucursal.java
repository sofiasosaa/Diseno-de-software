public class RetiroSucursal implements ServicioEnvio {

    @Override
    public CotizacionEnvio calcularEnvio(double pesoKg, double distanciaKm, String destino) {
        return new CotizacionEnvio("Retiro en Sucursal (" + destino + ")", 0.0, 1);
    }
}