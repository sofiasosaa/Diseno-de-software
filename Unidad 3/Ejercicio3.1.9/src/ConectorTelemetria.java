public interface ConectorTelemetria {
    String protocolo();
    void enviarTelemetria(String payload);
    void reconectar();
    String estadoOperativo();
}