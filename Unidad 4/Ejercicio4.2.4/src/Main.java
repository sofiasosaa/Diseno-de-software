public class Main {
    public static void main(String[] args) {
        ProductoDeseado auriculares = new ProductoDeseado("Auriculares Inalámbricos", 100000.0);
        auriculares.suscribir(new AlertaCorreoDeseos("cliente@tienda.com"));
        auriculares.suscribir(new AvisoPanelWeb());

        auriculares.actualizarPrecio(105000.0); // Sube: no dispara alerta de baja
        auriculares.actualizarPrecio(85000.0);  // Baja 15%: notifica a ambos
    }
}