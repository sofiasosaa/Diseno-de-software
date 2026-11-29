import java.util.ArrayList;
import java.util.List;

public class ProductoDeseado {

    private final String nombre;
    private double precioActual;
    private final List<ObservadorPrecio> observadores = new ArrayList<>();

    public ProductoDeseado(String nombre, double precioInicial) {
        if (precioInicial <= 0) {
            throw new IllegalArgumentException("El precio inicial debe ser mayor a cero.");
        }
        this.nombre = nombre;
        this.precioActual = precioInicial;
    }

    public void suscribir(ObservadorPrecio observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void desuscribir(ObservadorPrecio observador) {
        observadores.remove(observador);
    }

    public void actualizarPrecio(double nuevoPrecio) {
        if (nuevoPrecio <= 0) {
            throw new IllegalArgumentException("El nuevo precio debe ser mayor a cero.");
        }
        double anterior = this.precioActual;
        this.precioActual = nuevoPrecio;
        if (nuevoPrecio < anterior) {
            double rebaja = ((anterior - nuevoPrecio) / anterior) * 100.0;
            for (ObservadorPrecio obs : new ArrayList<>(observadores)) {
                obs.onBajaPrecio(nombre, anterior, nuevoPrecio, rebaja);
            }
        }
    }

    public double getPrecioActual() {
        return precioActual;
    }
}