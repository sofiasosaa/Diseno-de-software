public class FabricaCoAP implements FabricaConectorIoT {

    @Override
    public ConectorTelemetria crearConector(ConfiguracionCanalIoT config) {
        if (config == null || config.getEndpoint() == null || !config.getEndpoint().startsWith("coap")) {
            throw new ExcepcionInicializacionIoT("URI CoAP inválida.");
        }
        return new ConectorCoAP(config.getEndpoint());
    }
}