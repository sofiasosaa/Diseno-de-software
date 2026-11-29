public class Main {
    public static void main(String[] args) {
        EmisorNotificaciones porCorreo = new EmisorCorreo();
        porCorreo.notificarUsuario("sofia@ejemplo.com", "Tu turno fue confirmado.");

        EmisorNotificaciones porSms = new EmisorSMS();
        porSms.notificarUsuario("+5492610000000", "Recordatorio: vencimiento hoy.");
    }
}