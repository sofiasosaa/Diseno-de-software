public class EtiquetaEscritorioMinimal implements EtiquetaMinimal {

    private String texto;
    private final int tamanoFuente = 14;

    public EtiquetaEscritorioMinimal(String texto) {
        this.texto = texto;
    }

    @Override
    public String dibujar() {
        return "[Escritorio Label " + tamanoFuente + "pt] " + texto;
    }

    @Override
    public void actualizarTexto(String nuevoTexto) {
        this.texto = nuevoTexto;
        System.out.println("Etiqueta de escritorio actualizada a: " + this.texto);
    }
}