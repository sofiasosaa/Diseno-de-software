public class DepartamentoCompras implements ObservadorStock {

    @Override
    public void onStockActualizado(String sku, String nombreProducto, int stockActual, int umbralMinimo) {
        if (stockActual <= umbralMinimo) {
            int sugerido = (umbralMinimo * 3) - stockActual;
            System.out.println("[COMPRAS] Orden de reabastecimiento para [" + sku + "] " + nombreProducto
                    + " (stock: " + stockActual + ", umbral: " + umbralMinimo + ") -> Pedir " + sugerido + " u.");
        }
    }
}