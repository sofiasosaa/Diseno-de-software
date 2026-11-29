public class BotonOscuroEscritorio implements BotonUI {

    private final String etiqueta;

    public BotonOscuroEscritorio(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String renderizar() {
        return "[Desktop Dark Button: '" + etiqueta + "' | bg=#1E1E1E fg=#FFFFFF]";
    }

    @Override
    public void alPulsar() {
        System.out.println("Click en botón oscuro de escritorio '" + etiqueta + "'");
    }
}