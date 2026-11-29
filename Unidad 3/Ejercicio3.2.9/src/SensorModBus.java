public class SensorModBus implements SensorAmbiental {

    private final String puerto;
    private final int registro;

    public SensorModBus(String puerto, int registro) {
        this.puerto = puerto;
        this.registro = registro;
    }

    @Override
    public String protocolo() {
        return "MODBUS";
    }

    @Override
    public double leerTemperatura() {
        return 24.6;
    }

    @Override
    public String estadoCanal() {
        return "ONLINE | Puerto=" + puerto + " | Reg=0x" + Integer.toHexString(registro);
    }
}