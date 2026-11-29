public class EditorEnriquecido extends EditorDocumentos {

    @Override
    protected Documento crearDocumento(String titulo, String contenido) {
        return new DocumentoEnriquecido(titulo, contenido);
    }
}
