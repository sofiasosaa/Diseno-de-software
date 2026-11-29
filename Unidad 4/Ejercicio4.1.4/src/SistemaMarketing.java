public class SistemaMarketing implements ObservadorStock {

    @Override
    public void onStockActualizado(String sku, String nombreProducto, int stockActual, int umbralMinimo) {
        if (stockActual > 0 && stockActual <= umbralMinimo) {
            System.out.println("[MARKETING] Activando campaña 'Últimas unidades' para " + nombreProducto
                    + " (" + stockActual + " disponibles).");
        } else if (stockActual == 0) {
            System.out.println("[MARKETING] Pausando anuncios activos de " + nombreProducto + " (sin stock).");
        }
    }
}