public class DocumentoTextoPlano implements Documento {

    private final String contenido;

    public DocumentoTextoPlano(String contenido) {
        this.contenido = contenido != null ? contenido : "";
    }

    @Override
    public void abrir() {
        System.out.println("Abriendo documento de texto plano (.txt)...");
    }

    @Override
    public String renderizar() {
        return "[TXT] " + contenido;
    }
}