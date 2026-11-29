public class EmisorSMS extends EmisorNotificaciones {

    @Override
    protected Notificacion crearNotificacion() {
        return new NotificacionSMS();
    }
}