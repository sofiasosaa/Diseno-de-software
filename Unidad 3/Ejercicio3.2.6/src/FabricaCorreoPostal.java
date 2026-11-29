public class FabricaCorreoPostal extends FabricaMetodoEnvio {

    @Override
    protected void validarDestino(String destino) {
        if (destino == null || destino.isBlank()) {
            throw new IllegalArgumentException("El domicilio de destino es obligatorio para Correo Postal.");
        }
    }

    @Override
    protected ServicioEnvio crearServicioEnvio() {
        return new EnvioCorreoPostal();
    }
}