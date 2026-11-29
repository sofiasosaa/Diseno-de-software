public abstract class EditorDocumentos {

    public void mostrarDocumento(String titulo, String contenido) {
        Documento doc = crearDocumento(titulo, contenido);
        doc.abrir();
        System.out.println(doc.renderizar());
    }

    protected abstract Documento crearDocumento(String titulo, String contenido);
}
