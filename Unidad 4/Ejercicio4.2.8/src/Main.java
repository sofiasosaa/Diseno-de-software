public class Main {
    public static void main(String[] args) {
        ProductoAlmacen teclado = new ProductoAlmacen("TEC-MEC-01", 20);
        teclado.suscribir(new ModuloFacturacionInventario());
        teclado.suscribir(new ModuloEstadisticasInventario());

        teclado.ajustarStock(-3);
        teclado.ajustarStock(10);
    }
}