public class FabricaSensorSPI implements FabricaSensorAmbiental {

    @Override
    public SensorAmbiental crearSensor(ConfiguracionBusSensor config) {
        if (config == null || config.getFrecuenciaHz() <= 0) {
            throw new ExcepcionHardwareSensor("Frecuencia de reloj SPI debe ser positiva.");
        }
        return new SensorSPI(config.getPuertoOInterfaz(), config.getDireccionMemoria());
    }
}