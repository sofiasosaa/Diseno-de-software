public class FabricaSensorModBus implements FabricaSensorAmbiental {

    @Override
    public SensorAmbiental crearSensor(ConfiguracionBusSensor config) {
        if (config == null || config.getPuertoOInterfaz() == null || config.getPuertoOInterfaz().isBlank()) {
            throw new ExcepcionHardwareSensor("Puerto serie/RS485 ModBus inválido.");
        }
        if (config.getDireccionMemoria() <= 0) {
            throw new ExcepcionHardwareSensor("Registro ModBus debe ser mayor a 0.");
        }
        return new SensorModBus(config.getPuertoOInterfaz(), config.getDireccionMemoria());
    }
}