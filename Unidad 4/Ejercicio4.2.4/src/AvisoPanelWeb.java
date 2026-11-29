public class AvisoPanelWeb implements ObservadorPrecio {

    @Override
    public void onBajaPrecio(String nombreProducto, double precioAnterior, double precioNuevo, double porcentajeRebaja) {
        if (porcentajeRebaja >= 10.0) {
            System.out.printf("[PANEL WEB - DESTACADO] Gran oferta en %s: -%.1f%% ($%.2f)%n",
                    nombreProducto, porcentajeRebaja, precioNuevo);
        } else {
            System.out.printf("[PANEL WEB] Nuevo precio en %s: $%.2f (-%.1f%%)%n",
                    nombreProducto, precioNuevo, porcentajeRebaja);
        }
    }
}