public class FabricaMQTT implements FabricaConectorIoT {

    @Override
    public ConectorTelemetria crearConector(ConfiguracionCanalIoT config) {
        if (config == null || config.getEndpoint() == null || !config.getEndpoint().startsWith("mqtt")) {
            throw new ExcepcionInicializacionIoT("Endpoint MQTT inválido.");
        }
        if (config.getTokenSeguridad() == null || config.getTokenSeguridad().isBlank()) {
            throw new ExcepcionInicializacionIoT("Credencial/token MQTT obligatoria.");
        }
        return new ConectorMQTT(config.getEndpoint());
    }
}
