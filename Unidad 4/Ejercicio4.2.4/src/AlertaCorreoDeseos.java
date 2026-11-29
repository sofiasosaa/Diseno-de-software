public class AlertaCorreoDeseos implements ObservadorPrecio {

    private final String emailUsuario;

    public AlertaCorreoDeseos(String emailUsuario) {
        this.emailUsuario = emailUsuario;
    }

    @Override
    public void onBajaPrecio(String nombreProducto, double precioAnterior, double precioNuevo, double porcentajeRebaja) {
        System.out.printf("[EMAIL -> %s] ¡Bajó '%s'! De $%.2f a $%.2f (%.1f%% OFF)%n",
                emailUsuario, nombreProducto, precioAnterior, precioNuevo, porcentajeRebaja);
    }
}