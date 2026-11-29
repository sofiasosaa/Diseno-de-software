public class ModuloPrestamos {

    private final ConfiguracionBiblioteca config = ConfiguracionBiblioteca.getInstancia();

    public void actualizarPolitica(String nombre, int maxLibros, int diasPlazo) {
        config.setNombreBiblioteca(nombre);
        config.setMaxLibrosPorSocio(maxLibros);
        config.setPlazoDevolucionDias(diasPlazo);
    }

    public void mostrarResumen() {
        System.out.println("[Préstamos] " + config.getNombreBiblioteca()
                + " | Máx. libros: " + config.getMaxLibrosPorSocio()
                + " | Plazo: " + config.getPlazoDevolucionDias() + " días");
    }

    public ConfiguracionBiblioteca getConfiguracion() {
        return config;
    }
}