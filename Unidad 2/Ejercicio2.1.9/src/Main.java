public class Main {
    public static void main(String[] args) throws InterruptedException {

        ColectorMetricas colector = ColectorMetricas.getInstance();
        System.out.println("¿Misma instancia? " + (colector == ColectorMetricas.getInstance()));

        // 4 componentes distintos (hilos) reportan métricas a la vez
        Thread[] hilos = new Thread[4];
        for (int i = 0; i < hilos.length; i++) {
            hilos[i] = new Thread(() -> {
                ColectorMetricas c = ColectorMetricas.getInstance();
                for (int j = 0; j < 1000; j++) {
                    c.incrementar("peticiones");
                    c.registrarLatencia("respuesta", j == 0 ? 100 : 10);
                }
            });
            hilos[i].start();
        }
        for (Thread h : hilos) {
            h.join();
        }

        // Errores registrados desde otro punto de la aplicación
        colector.incrementar("errores");
        colector.incrementar("errores");
        colector.incrementar("errores");

        System.out.println(colector.exportarResumen());
    }
}