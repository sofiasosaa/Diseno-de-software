public class EnvioExpresoPrivado implements ServicioEnvio {

    @Override
    public CotizacionEnvio calcularEnvio(double pesoKg, double distanciaKm, String destino) {
        double recargoExpress = 2500.0;
        double costo = 2000.0 + (pesoKg * 320.0) + (distanciaKm * 25.0) + recargoExpress;
        return new CotizacionEnvio("Envío Expreso Privado (" + destino + ")", costo, 2);
    }
}