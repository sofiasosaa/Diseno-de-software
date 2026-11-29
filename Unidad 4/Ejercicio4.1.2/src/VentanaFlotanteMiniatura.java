public class VentanaFlotanteMiniatura implements ObservadorReproductor {

    @Override
    public void onCambioEstado(String cancion, EstadoReproduccion estado) {
        System.out.println("[Miniatura Flotante] Estado: " + estado + " | Pista: " + cancion);
    }
}