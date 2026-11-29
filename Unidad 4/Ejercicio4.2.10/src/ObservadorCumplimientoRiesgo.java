public interface ObservadorCumplimientoRiesgo {
    String getNombreEntidad();
    void procesarAlteracionRiesgo(EventoRiesgoCorporativo evento);
}