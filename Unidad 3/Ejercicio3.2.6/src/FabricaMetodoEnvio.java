public abstract class FabricaMetodoEnvio {

    public CotizacionEnvio cotizarOrden(double pesoKg, double distanciaKm, String destino) {
        if (pesoKg <= 0 || distanciaKm < 0) {
            throw new IllegalArgumentException("Peso y distancia deben ser válidos.");
        }
        validarDestino(destino);
        ServicioEnvio servicio = crearServicioEnvio();
        return servicio.calcularEnvio(pesoKg, distanciaKm, destino.trim());
    }

    protected abstract void validarDestino(String destino);

    protected abstract ServicioEnvio crearServicioEnvio();
}