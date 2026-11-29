public class BarraInferiorControl implements ObservadorReproductor {

    @Override
    public void onCambioEstado(String cancion, EstadoReproduccion estado) {
        System.out.println("[Barra Inferior] " + estado + " -> " + cancion);
    }
}