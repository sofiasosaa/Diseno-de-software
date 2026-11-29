public interface ObservadorRiesgoLegal {
    String getNombreSubsitema();
    void evaluarCambioRiesgo(CambioPerfilRiesgo cambio);
}