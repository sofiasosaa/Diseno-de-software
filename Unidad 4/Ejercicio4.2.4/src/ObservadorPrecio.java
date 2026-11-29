public interface ObservadorPrecio {
    void onBajaPrecio(String nombreProducto, double precioAnterior, double precioNuevo, double porcentajeRebaja);
}