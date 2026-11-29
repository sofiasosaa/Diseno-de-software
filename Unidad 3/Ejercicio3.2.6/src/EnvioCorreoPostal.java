public class EnvioCorreoPostal implements ServicioEnvio {

    @Override
    public CotizacionEnvio calcularEnvio(double pesoKg, double distanciaKm, String destino) {
        double costo = 1200.0 + (pesoKg * 180.0) + (distanciaKm * 12.0);
        return new CotizacionEnvio("Correo Postal Tradicional (" + destino + ")", costo, 5);
    }
}