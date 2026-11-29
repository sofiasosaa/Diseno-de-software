public class FabricaHTTP implements FabricaConectorIoT {

    @Override
    public ConectorTelemetria crearConector(ConfiguracionCanalIoT config) {
        if (config == null || config.getEndpoint() == null || !config.getEndpoint().startsWith("https://")) {
            throw new ExcepcionInicializacionIoT("HTTP de telemetría requiere endpoint https://");
        }
        if (config.getTokenSeguridad() == null || config.getTokenSeguridad().isBlank()) {
            throw new ExcepcionInicializacionIoT("Token de autenticación HTTP obligatorio.");
        }
        return new ConectorHTTP(config.getEndpoint());
    }
}