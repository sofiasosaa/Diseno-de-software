public class ModuloFacturacionInventario implements ObservadorInventario {

    @Override
    public void onCambioStock(String sku, int stockAnterior, int stockNuevo) {
        if (stockNuevo < stockAnterior) {
            int vendidas = stockAnterior - stockNuevo;
            System.out.println("[Facturación] Preparando comprobante por " + vendidas + " unidad(es) de SKU " + sku);
        }
    }
}