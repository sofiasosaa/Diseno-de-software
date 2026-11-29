public class ConectorHTTP implements ConectorTelemetria {

    private final String url;
    private int reconexiones = 0;

    public ConectorHTTP(String url) {
        this.url = url;
    }

    @Override
    public String protocolo() {
        return "HTTP";
    }

    @Override
    public void enviarTelemetria(String payload) {
        System.out.println("[HTTP POST -> " + url + "] Body: " + payload);
    }

    @Override
    public void reconectar() {
        reconexiones++;
        System.out.println("[HTTP -> " + url + "] Renovando sesión #" + reconexiones);
    }

    @Override
    public String estadoOperativo() {
        return "ACTIVO | URL=" + url + " | Reconexiones=" + reconexiones;
    }
}