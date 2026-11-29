public interface ObservadorInventario {
    void onCambioStock(String sku, int stockAnterior, int stockNuevo);
}