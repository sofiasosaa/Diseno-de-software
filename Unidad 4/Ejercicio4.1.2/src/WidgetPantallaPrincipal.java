public class WidgetPantallaPrincipal implements ObservadorReproductor {

    @Override
    public void onCambioEstado(String cancion, EstadoReproduccion estado) {
        System.out.println("[Widget Home] " + cancion + " [" + estado + "]");
    }
}