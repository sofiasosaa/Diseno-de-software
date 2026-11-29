public class SensorI2C implements SensorAmbiental {

    private final String bus;
    private final int direccion;

    public SensorI2C(String bus, int direccion) {
        this.bus = bus;
        this.direccion = direccion;
    }

    @Override
    public String protocolo() {
        return "I2C";
    }

    @Override
    public double leerTemperatura() {
        return 22.1;
    }

    @Override
    public String estadoCanal() {
        return "ONLINE | Bus=" + bus + " | Addr=0x" + Integer.toHexString(direccion);
    }
}