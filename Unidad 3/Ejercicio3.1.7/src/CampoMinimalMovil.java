public class CampoMinimalMovil implements CampoTextoUI {

    private final String placeholder;

    public CampoMinimalMovil(String placeholder) {
        this.placeholder = placeholder;
    }

    @Override
    public String renderizar() {
        return "[Mobile Minimal UnderlineInput: placeholder='" + placeholder + "']";
    }

    @Override
    public void alEscribir(String texto) {
        System.out.println("Teclado móvil ingresó: " + texto);
    }
}