public interface ObservadorStock {
    void onStockActualizado(String sku, String nombreProducto, int stockActual, int umbralMinimo);
}