public class NotificacionCorreo implements Notificacion {

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[EMAIL] Para: " + destinatario + " | Asunto: Alerta del sistema | Mensaje: " + mensaje);
    }
}
