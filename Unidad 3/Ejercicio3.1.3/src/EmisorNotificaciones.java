public abstract class EmisorNotificaciones {

    protected abstract Notificacion crearNotificacion();

    public void notificarUsuario(String destinatario, String mensaje) {
        Notificacion notificacion = crearNotificacion();
        notificacion.enviar(destinatario, mensaje);
    }
}