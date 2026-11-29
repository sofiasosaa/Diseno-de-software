import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        FabricaComprobantesFiscales fabrica = FabricaComprobantesFiscales.getInstancia();

        ContextoFiscal ctxAr = new ContextoFiscal(
                "AR",
                "30-71234567-8",
                125000.0,
                Map.of("puntoVenta", "0005", "tipoComprobante", "B")
        );
        System.out.println(fabrica.generarComprobante(ctxAr));

        ExecutorService pool = Executors.newFixedThreadPool(6);
        CountDownLatch latch = new CountDownLatch(6);
        for (int i = 1; i <= 6; i++) {
            int folio = 100 + i;
            pool.submit(() -> {
                try {
                    ContextoFiscal ctxCl = new ContextoFiscal(
                            "CL",
                            "76.543.210-9",
                            89500.0,
                            Map.of("tipoDTE", "33", "folio", String.valueOf(folio))
                    );
                    ComprobanteFiscalElectronico comp = FabricaComprobantesFiscales.getInstancia().generarComprobante(ctxCl);
                    System.out.println("Emitido en hilo " + Thread.currentThread().getName() + " -> " + comp.getCodigoAutorizacion());
                } finally {
                    latch.countDown();
                }
            });
        }
        latch.await();
        pool.shutdown();
    }
}