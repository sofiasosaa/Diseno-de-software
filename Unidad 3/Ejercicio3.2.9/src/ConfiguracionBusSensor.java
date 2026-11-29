public class ConfiguracionBusSensor {

    private final String puertoOInterfaz;
    private final int direccionMemoria;
    private final int frecuenciaHz;

    public ConfiguracionBusSensor(String puertoOInterfaz, int direccionMemoria, int frecuenciaHz) {
        this.puertoOInterfaz = puertoOInterfaz;
        this.direccionMemoria = direccionMemoria;
        this.frecuenciaHz = frecuenciaHz;
    }

    public String getPuertoOInterfaz() {
        return puertoOInterfaz;
    }

    public int getDireccionMemoria() {
        return direccionMemoria;
    }

    public int getFrecuenciaHz() {
        return frecuenciaHz;
    }
}