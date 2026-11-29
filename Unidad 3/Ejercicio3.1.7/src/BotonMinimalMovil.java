public class BotonMinimalMovil implements BotonUI {

    private final String etiqueta;

    public BotonMinimalMovil(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String renderizar() {
        return "[Mobile Minimal PillButton: '" + etiqueta + "' | flat shadow=none]";
    }

    @Override
    public void alPulsar() {
        System.out.println("Tap en botón minimalista móvil '" + etiqueta + "'");
    }
}