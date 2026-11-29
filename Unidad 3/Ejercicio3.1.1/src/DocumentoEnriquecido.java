public class DocumentoEnriquecido implements Documento {

    private final String titulo;
    private final String contenido;

    public DocumentoEnriquecido(String titulo, String contenido) {
        this.titulo = titulo != null ? titulo : "Sin título";
        this.contenido = contenido != null ? contenido : "";
    }

    @Override
    public void abrir() {
        System.out.println("Abriendo documento enriquecido con estilos (.rtf/.docx)...");
    }

    @Override
    public String renderizar() {
        return "<h1>" + titulo + "</h1><p>" + contenido + "</p>";
    }
}