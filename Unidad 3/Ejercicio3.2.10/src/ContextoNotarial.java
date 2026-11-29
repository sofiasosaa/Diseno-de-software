import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class ContextoNotarial {

    private final String jurisdiccion;
    private final String titular;
    private final String identificacionTitular;
    private final String matriculaInmueble;
    private final Map<String, String> requisitosRegistrales;

    public ContextoNotarial(String jurisdiccion, String titular, String identificacionTitular,
                            String matriculaInmueble, Map<String, String> requisitosRegistrales) {
        this.jurisdiccion = jurisdiccion;
        this.titular = titular;
        this.identificacionTitular = identificacionTitular;
        this.matriculaInmueble = matriculaInmueble;
        this.requisitosRegistrales = requisitosRegistrales != null
                ? Collections.unmodifiableMap(new HashMap<>(requisitosRegistrales))
                : Collections.emptyMap();
    }

    public String getJurisdiccion() {
        return jurisdiccion;
    }

    public String getTitular() {
        return titular;
    }

    public String getIdentificacionTitular() {
        return identificacionTitular;
    }

    public String getMatriculaInmueble() {
        return matriculaInmueble;
    }

    public String getRequisito(String clave) {
        return requisitosRegistrales.get(clave);
    }
}