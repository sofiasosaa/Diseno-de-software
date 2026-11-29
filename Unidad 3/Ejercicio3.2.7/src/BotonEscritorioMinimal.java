public class BotonEscritorioMinimal implements BotonMinimal {

    private final String texto;
    private final int ancho = 140;
    private final int alto = 36;

    public BotonEscritorioMinimal(String texto) {
        this.texto = texto;
    }

    @Override
    public String dibujar() {
        return "[Escritorio Botón " + ancho + "x" + alto + "px] '" + texto + "'";
    }

    @Override
    public void pulsar() {
        System.out.println("Evento click de escritorio en botón '" + texto + "'");
    }
}