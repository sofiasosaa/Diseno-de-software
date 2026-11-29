import java.util.ArrayList;
import java.util.List;

public class ProductoAlmacen {

    private final String sku;
    private int stock;
    private final List<ObservadorInventario> observadores = new ArrayList<>();

    public ProductoAlmacen(String sku, int stockInicial) {
        if (stockInicial < 0) {
            throw new IllegalArgumentException("El stock inicial no puede ser negativo.");
        }
        this.sku = sku;
        this.stock = stockInicial;
    }

    public void suscribir(ObservadorInventario observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void desuscribir(ObservadorInventario observador) {
        observadores.remove(observador);
    }

    public void ajustarStock(int delta) {
        int nuevoStock = this.stock + delta;
        if (nuevoStock < 0) {
            throw new IllegalStateException("Stock insuficiente en " + sku);
        }
        int anterior = this.stock;
        this.stock = nuevoStock;
        for (ObservadorInventario obs : new ArrayList<>(observadores)) {
            obs.onCambioStock(sku, anterior, this.stock);
        }
    }
}