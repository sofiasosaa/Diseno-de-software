public class Main {
    public static void main(String[] args) {
        EditorDocumentos editorPlano = new EditorTextoPlano();
        editorPlano.mostrarDocumento("Notas", "Hola mundo desde texto plano.");

        EditorDocumentos editorRich = new EditorEnriquecido();
        editorRich.mostrarDocumento("Informe", "Texto con formato enriquecido.");
    }
}