public class FabricaRetiroSucursal extends FabricaMetodoEnvio {

    @Override
    protected void validarDestino(String destino) {
        if (destino == null || !destino.toUpperCase().contains("SUCURSAL")) {
            throw new IllegalArgumentException("Debe indicar una sucursal habilitada para retiro.");
        }
    }

    @Override
    protected ServicioEnvio crearServicioEnvio() {
        return new RetiroSucursal();
    }
}