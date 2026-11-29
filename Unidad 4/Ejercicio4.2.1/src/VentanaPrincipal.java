public class VentanaPrincipal {

    private final String titulo;

    public VentanaPrincipal(String titulo) {
        this.titulo = titulo;
    }

    public void manejarClicGuardar(String boton, int totalClics) {
        System.out.println("[" + titulo + "] Acción ejecutada por '" + boton + "' (clic #" + totalClics + ")");
    }
}