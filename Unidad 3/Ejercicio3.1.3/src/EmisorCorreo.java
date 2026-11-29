public class EmisorCorreo extends EmisorNotificaciones {

    @Override
    protected Notificacion crearNotificacion() {
        return new NotificacionCorreo();
    }
}
