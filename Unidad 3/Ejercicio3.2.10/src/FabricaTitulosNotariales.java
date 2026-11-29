import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class FabricaTitulosNotariales {

    private static volatile FabricaTitulosNotariales instancia;
    private final Map<String, EmisorTituloPropiedad> emisores = new ConcurrentHashMap<>();

    private FabricaTitulosNotariales() {
        emisores.put("AR-MZA", new EmisorTituloMendoza());
        emisores.put("AR-CABA", new EmisorTituloCABA());
    }

    public static FabricaTitulosNotariales getInstancia() {
        if (instancia == null) {
            synchronized (FabricaTitulosNotariales.class) {
                if (instancia == null) {
                    instancia = new FabricaTitulosNotariales();
                }
            }
        }
        return instancia;
    }

    public TituloPropiedadElectronico emitirDocumento(ContextoNotarial contexto) {
        if (contexto == null || contexto.getJurisdiccion() == null || contexto.getJurisdiccion().isBlank()) {
            throw new IllegalArgumentException("La jurisdicción notarial es obligatoria.");
        }
        EmisorTituloPropiedad emisor = emisores.get(contexto.getJurisdiccion().trim().toUpperCase());
        if (emisor == null) {
            throw new IllegalArgumentException("Jurisdicción no registrada: " + contexto.getJurisdiccion());
        }
        return emisor.emitirTitulo(contexto);
    }
}