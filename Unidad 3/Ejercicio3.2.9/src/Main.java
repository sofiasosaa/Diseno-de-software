public class Main {
    public static void main(String[] args) {
        CentroTelemetriaAmbiental centro = new CentroTelemetriaAmbiental();
        centro.registrarFabrica("MODBUS", new FabricaSensorModBus());
        centro.registrarFabrica("I2C", new FabricaSensorI2C());
        centro.registrarFabrica("SPI", new FabricaSensorSPI());

        centro.inicializarSensor("I2C", new ConfiguracionBusSensor("i2c-1", 0x48, 100000));
        centro.inicializarSensor("MODBUS", new ConfiguracionBusSensor("COM3", 0x10, 9600));

        System.out.println("Métricas registradas: " + centro.getMetricasIniciales());
    }
}