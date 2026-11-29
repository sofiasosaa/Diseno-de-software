import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {

        AuditorSeguridad auditor = AuditorSeguridad.getInstance();
        System.out.println("¿Misma instancia? " + (auditor == AuditorSeguridad.getInstance()));

        auditor.registrar("S-001", "ana", "TRANSFERENCIA 500 USD");
        auditor.registrar("S-002", "luis", "CAMBIO DE PRIVILEGIOS a ADMIN");
        auditor.registrar("S-001", "ana", "CIERRE DE SESION");

        Thread[] hilos = new Thread[4];
        for (int i = 0; i < hilos.length; i++) {
            final int n = i;
            hilos[i] = new Thread(() -> {
                for (int j = 0; j < 100; j++) {
                    AuditorSeguridad.getInstance().registrar("S-10" + n, "op" + n, "CONSULTA " + j);
                }
            });
            hilos[i].start();
        }
        for (Thread h : hilos) {
            h.join();
        }

        System.out.println("Total de registros: " + auditor.totalRegistros());
        System.out.println("¿Orden cronológico válido? " + auditor.verificarOrden());

        List<RegistroAuditoria> traza = auditor.consultarTraza();
        for (int i = 0; i < 3; i++) {
            System.out.println(traza.get(i));
        }

        try {
            traza.add(null);
        } catch (UnsupportedOperationException e) {
            System.out.println("Modificación de la traza bloqueada.");
        }

        Constructor<AuditorSeguridad> c = AuditorSeguridad.class.getDeclaredConstructor();
        c.setAccessible(true);
        try {
            c.newInstance();
        } catch (InvocationTargetException e) {
            System.out.println("Reflexión bloqueada: " + e.getCause().getMessage());
        }
    }
}