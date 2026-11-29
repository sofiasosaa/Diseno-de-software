import java.util.ArrayList;
import java.util.List;

public class ProductoInventario {

    private final String sku;
    private final String nombre;
    private final int umbralMinimo;
    private int stockActual;
    private final List<ObservadorStock> observadores = new ArrayList<>();

    public ProductoInventario(String sku, String nombre, int stockInicial, int umbralMinimo) {
        if (stockInicial < 0 || umbralMinimo < 0) {
            throw new IllegalArgumentException("Stock y umbral deben ser mayores o iguales a cero.");
        }
        this.sku = sku;
        this.nombre = nombre;
        this.stockActual = stockInicial;
        this.umbralMinimo = umbralMinimo;
    }

    public void suscribir(ObservadorStock observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void desuscribir(ObservadorStock observador) {
        observadores.remove(observador);
    }

    public void registrarVenta(int unidadesVendidas) {
        if (unidadesVendidas <= 0) {
            throw new IllegalArgumentException("Las unidades vendidas deben ser positivas.");
        }
        if (unidadesVendidas > stockActual) {
            throw new IllegalStateException("Stock insuficiente para vender " + unidadesVendidas + " unidades.");
        }
        this.stockActual -= unidadesVendidas;
        if (this.stockActual <= this.umbralMinimo) {
            notificarStockBajo();
        }
    }

    public int getStockActual() {
        return stockActual;
    }

    private void notificarStockBajo() {
        for (ObservadorStock obs : observadores) {
            obs.onStockActualizado(sku, nombre, stockActual, umbralMinimo);
        }
    }
}