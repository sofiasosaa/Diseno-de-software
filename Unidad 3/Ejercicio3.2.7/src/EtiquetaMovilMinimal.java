public class EtiquetaMovilMinimal implements EtiquetaMinimal {

    private String texto;
    private final int tamanoFuente = 16;

    public EtiquetaMovilMinimal(String texto) {
        this.texto = texto;
    }

    @Override
    public String dibujar() {
        return "[Móvil Label " + tamanoFuente + "sp] " + texto;
    }

    @Override
    public void actualizarTexto(String nuevoTexto) {
        this.texto = nuevoTexto;
        System.out.println("Etiqueta móvil actualizada a: " + this.texto);
    }
}