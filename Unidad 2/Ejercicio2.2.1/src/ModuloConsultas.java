public class ModuloConsultas {

    private final ConfiguracionBiblioteca config = ConfiguracionBiblioteca.getInstancia();

    public void mostrarParametros() {
        System.out.println("[Consultas] " + config.getNombreBiblioteca()
                + " | Máx. libros: " + config.getMaxLibrosPorSocio()
                + " | Plazo: " + config.getPlazoDevolucionDias() + " días");
    }

    public ConfiguracionBiblioteca getConfiguracion() {
        return config;
    }
}