public class NotificacionSMS implements Notificacion {

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[SMS] Teléfono: " + destinatario + " | Texto: " + mensaje);
    }
}