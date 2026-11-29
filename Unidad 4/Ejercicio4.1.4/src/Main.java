public class Main {
    public static void main(String[] args) {
        ProductoInventario notebook = new ProductoInventario("NB-15", "Notebook Pro 15", 12, 5);
        notebook.suscribir(new DepartamentoCompras());
        notebook.suscribir(new SistemaMarketing());

        notebook.registrarVenta(5);
        System.out.println("--- Nueva venta ---");
        notebook.registrarVenta(3);
    }
}