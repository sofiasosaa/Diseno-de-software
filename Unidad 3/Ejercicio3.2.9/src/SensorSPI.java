public class SensorSPI implements SensorAmbiental {

    private final String canal;
    private final int csPin;

    public SensorSPI(String canal, int csPin) {
        this.canal = canal;
        this.csPin = csPin;
    }

    @Override
    public String protocolo() {
        return "SPI";
    }

    @Override
    public double leerTemperatura() {
        return 25.8;
    }

    @Override
    public String estadoCanal() {
        return "ONLINE | Canal=" + canal + " | CS=" + csPin;
    }
}