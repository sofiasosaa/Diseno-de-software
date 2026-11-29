public class FabricaEnvioExpreso extends FabricaMetodoEnvio {

    @Override
    protected void validarDestino(String destino) {
        if (destino == null || destino.isBlank() || destino.length() < 4) {
            throw new IllegalArgumentException("Destino insuficiente para envío expreso.");
        }
    }

    @Override
    protected ServicioEnvio crearServicioEnvio() {
        return new EnvioExpresoPrivado();
    }
}