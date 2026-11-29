public class FabricaSensorI2C implements FabricaSensorAmbiental {

    @Override
    public SensorAmbiental crearSensor(ConfiguracionBusSensor config) {
        if (config == null || config.getDireccionMemoria() < 0x03 || config.getDireccionMemoria() > 0x77) {
            throw new ExcepcionHardwareSensor("Dirección I2C fuera de rango válido (0x03 - 0x77).");
        }
        return new SensorI2C(config.getPuertoOInterfaz(), config.getDireccionMemoria());
    }
}