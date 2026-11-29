public class CampoOscuroEscritorio implements CampoTextoUI {

    private final String placeholder;

    public CampoOscuroEscritorio(String placeholder) {
        this.placeholder = placeholder;
    }

    @Override
    public String renderizar() {
        return "[Desktop Dark Input: placeholder='" + placeholder + "' | border=#444]";
    }

    @Override
    public void alEscribir(String texto) {
        System.out.println("Escribiendo en campo oscuro de escritorio: " + texto);
    }
}