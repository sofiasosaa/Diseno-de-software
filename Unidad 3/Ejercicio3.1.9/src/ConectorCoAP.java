public class ConectorCoAP implements ConectorTelemetria {

    private final String uri;
    private int reconexiones = 0;

    public ConectorCoAP(String uri) {
        this.uri = uri;
    }

    @Override
    public String protocolo() {
        return "CoAP";
    }

    @Override
    public void enviarTelemetria(String payload) {
        System.out.println("[CoAP UDP -> " + uri + "] Payload: " + payload);
    }

    @Override
    public void reconectar() {
        reconexiones++;
        System.out.println("[CoAP -> " + uri + "] Reintento #" + reconexiones);
    }

    @Override
    public String estadoOperativo() {
        return "LISTO | URI=" + uri + " | Reconexiones=" + reconexiones;
    }
}