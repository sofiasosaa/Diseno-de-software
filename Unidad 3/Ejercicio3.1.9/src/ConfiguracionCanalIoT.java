public class ConfiguracionCanalIoT {

    private final String endpoint;
    private final String tokenSeguridad;
    private final boolean tlsHabilitado;

    public ConfiguracionCanalIoT(String endpoint, String tokenSeguridad, boolean tlsHabilitado) {
        this.endpoint = endpoint;
        this.tokenSeguridad = tokenSeguridad;
        this.tlsHabilitado = tlsHabilitado;
    }

    public String getEndpoint() {
        return endpoint;
    }

    public String getTokenSeguridad() {
        return tokenSeguridad;
    }

    public boolean isTlsHabilitado() {
        return tlsHabilitado;
    }
}