import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class FabricaComprobantesFiscales {

    private static volatile FabricaComprobantesFiscales instancia;
    private final Map<String, EmisorFiscal> emisoresPorPais;

    private FabricaComprobantesFiscales() {
        this.emisoresPorPais = new ConcurrentHashMap<>();
        this.emisoresPorPais.put("AR", new EmisorFiscalArgentina());
        this.emisoresPorPais.put("CL", new EmisorFiscalChile());
    }

    public static FabricaComprobantesFiscales getInstancia() {
        if (instancia == null) {
            synchronized (FabricaComprobantesFiscales.class) {
                if (instancia == null) {
                    instancia = new FabricaComprobantesFiscales();
                }
            }
        }
        return instancia;
    }

    public ComprobanteFiscalElectronico generarComprobante(ContextoFiscal contexto) {
        if (contexto == null || contexto.getPais() == null || contexto.getPais().isBlank()) {
            throw new IllegalArgumentException("La jurisdicción (país) es obligatoria.");
        }
        EmisorFiscal emisor = emisoresPorPais.get(contexto.getPais().trim().toUpperCase());
        if (emisor == null) {
            throw new IllegalArgumentException("Jurisdicción fiscal no soportada: " + contexto.getPais());
        }
        return emisor.emitirComprobante(contexto);
    }
}