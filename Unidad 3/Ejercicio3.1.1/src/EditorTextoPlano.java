public class EditorTextoPlano extends EditorDocumentos {

    @Override
    protected Documento crearDocumento(String titulo, String contenido) {
        return new DocumentoTextoPlano(contenido);
    }
}
