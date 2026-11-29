import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        FabricaTitulosNotariales fabrica = FabricaTitulosNotariales.getInstancia();

        ContextoNotarial ctxMza = new ContextoNotarial(
                "AR-MZA",
                "Sofía Sosa",
                "27-38900111-4",
                "MAT-88421",
                Map.of("registroEscribano", "ESC-14", "folioReal", "FR-2026-99")
        );
        System.out.println(fabrica.emitirDocumento(ctxMza));

        ExecutorService pool = Executors.newFixedThreadPool(4);
        CountDownLatch latch = new CountDownLatch(4);
        for (int i = 1; i <= 4; i++) {
            String partida = "PART-" + (500 + i);
            pool.submit(() -> {
                try {
                    ContextoNotarial ctxCaba = new ContextoNotarial(
                            "AR-CABA",
                            "Titular Simulado",
                            "20-30111222-9",
                            "MAT-1020" + partida,
                            Map.of("partidaCatastral", partida)
                    );
                    TituloPropiedadElectronico titulo = FabricaTitulosNotariales.getInstancia().emitirDocumento(ctxCaba);
                    System.out.println("Emitido -> " + titulo.getCodigoValidacionNotarial());
                } finally {
                    latch.countDown();
                }
            });
        }
        latch.await();
        pool.shutdown();
    }
}