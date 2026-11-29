import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class ContextoFiscal {

    private final String pais;
    private final String cuitOrTaxId;
    private final double importeTotal;
    private final Map<String, String> camposJurisdiccion;

    public ContextoFiscal(String pais, String cuitOrTaxId, double importeTotal, Map<String, String> camposJurisdiccion) {
        this.pais = pais;
        this.cuitOrTaxId = cuitOrTaxId;
        this.importeTotal = importeTotal;
        this.camposJurisdiccion = camposJurisdiccion != null
                ? Collections.unmodifiableMap(new HashMap<>(camposJurisdiccion))
                : Collections.emptyMap();
    }

    public String getPais() {
        return pais;
    }

    public String getCuitOrTaxId() {
        return cuitOrTaxId;
    }

    public double getImporteTotal() {
        return importeTotal;
    }

    public String getCampo(String clave) {
        return camposJurisdiccion.get(clave);
    }
}