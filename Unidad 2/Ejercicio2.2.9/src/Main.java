import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        String[] sectores = {"Recepción", "Facturación", "Archivo"};
        int totalDocumentos = 30;
        int hilos = 10;

        ExecutorService pool = Executors.newFixedThreadPool(hilos);
        CountDownLatch inicio = new CountDownLatch(1);
        CountDownLatch fin = new CountDownLatch(totalDocumentos);

        for (int i = 1; i <= totalDocumentos; i++) {
            int num = i;
            String sector = sectores[i % sectores.length];
            pool.submit(() -> {
                try {
                    inicio.await();
                    ColaImpresion gestor = ColaImpresion.getInstancia();
                    gestor.encolar(new DocumentoImpresion("DOC-" + num, "Informe_" + num + ".pdf", sector, (num % 5) + 1));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    fin.countDown();
                }
            });
        }

        inicio.countDown();
        fin.await();
        pool.shutdown();

        ColaImpresion gestor = ColaImpresion.getInstancia();
        int impresos = gestor.procesarTodosPendientes();
        System.out.println("Total de trabajos en informe: " + gestor.getInformeProcesados().size()
                + " (procesados en esta tanda: " + impresos + ")");
    }
}