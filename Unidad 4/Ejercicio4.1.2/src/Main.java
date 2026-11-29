public class Main {
    public static void main(String[] args) {
        ReproductorMultimedia reproductor = new ReproductorMultimedia();

        reproductor.registrarVista(new BarraInferiorControl());
        reproductor.registrarVista(new VentanaFlotanteMiniatura());
        reproductor.registrarVista(new WidgetPantallaPrincipal());

        reproductor.reproducirCancion("Cerati - Puente");
        System.out.println();
        reproductor.pausar();
        System.out.println();
        reproductor.detener();
    }
}