public class BotonMovilMinimal implements BotonMinimal {

    private final String texto;
    private final int ancho = 280;
    private final int alto = 48;

    public BotonMovilMinimal(String texto) {
        this.texto = texto;
    }

    @Override
    public String dibujar() {
        return "[Móvil Botón " + ancho + "x" + alto + "dp] '" + texto + "'";
    }

    @Override
    public void pulsar() {
        System.out.println("Evento touch en botón móvil '" + texto + "'");
    }
}