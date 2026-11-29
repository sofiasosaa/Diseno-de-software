public class AlertaConsola implements AlertaServidor {

    @Override
    public void emitir(String mensaje) {
        System.out.println("[CONSOLA SERVIDOR] ALERTA: " + mensaje);
    }
}