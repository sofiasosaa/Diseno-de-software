public class Main {
    public static void main(String[] args) {
        GestorTelemetriaIoT gestor = new GestorTelemetriaIoT();
        gestor.registrarFabrica("MQTT", new FabricaMQTT());
        gestor.registrarFabrica("HTTP", new FabricaHTTP());
        gestor.registrarFabrica("COAP", new FabricaCoAP());

        ConectorTelemetria mqtt = gestor.inicializarCanal("MQTT",
                new ConfiguracionCanalIoT("mqtts://broker.planta.local:8883", "tok-9912", true));
        mqtt.enviarTelemetria("{\"temp\": 68.4, \"unidad\": \"C\"}");

        ConectorTelemetria coap = gestor.inicializarCanal("COAP",
                new ConfiguracionCanalIoT("coap://sensor-04.local:5683", "tok-sensor", false));
        coap.enviarTelemetria("{\"vibracion\": \"normal\"}");

        System.out.println("Métricas iniciales: " + gestor.obtenerMetricasIniciales());
    }
}