public class ConectorMQTT implements ConectorTelemetria {

    private final String brokerUrl;
    private int reconexiones = 0;

    public ConectorMQTT(String brokerUrl) {
        this.brokerUrl = brokerUrl;
    }

    @Override
    public String protocolo() {
        return "MQTT";
    }

    @Override
    public void enviarTelemetria(String payload) {
        System.out.println("[MQTT -> " + brokerUrl + "] Publicado: " + payload);
    }

    @Override
    public void reconectar() {
        reconexiones++;
        System.out.println("[MQTT -> " + brokerUrl + "] Reconexión #" + reconexiones + " exitosa.");
    }

    @Override
    public String estadoOperativo() {
        return "CONECTADO | Broker=" + brokerUrl + " | Reconexiones=" + reconexiones;
    }
}