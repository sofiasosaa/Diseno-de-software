public class AuditorConsola implements OyenteAuditoriaEmpleado {

    @Override
    public void registrarEvento(String tipoOperacion, String detalleEmpleado) {
        System.out.println("[AUDITORÍA CONSOLA] " + tipoOperacion + ": " + detalleEmpleado);
    }
}