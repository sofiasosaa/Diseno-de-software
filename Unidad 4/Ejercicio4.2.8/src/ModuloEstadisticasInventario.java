public class ModuloEstadisticasInventario implements ObservadorInventario {

    private int movimientos = 0;

    @Override
    public void onCambioStock(String sku, int stockAnterior, int stockNuevo) {
        movimientos++;
        System.out.println("[Estadísticas] Movimiento #" + movimientos + " en " + sku
                + ": " + stockAnterior + " -> " + stockNuevo);
    }
}