public interface ServicioEnvio {
    CotizacionEnvio calcularEnvio(double pesoKg, double distanciaKm, String destino);
}