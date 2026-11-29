import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EmisorTurnos {

    private static EmisorTurnos instancia;
    private int ultimoNumero;
    private final List<TurnoEmitido> historial;

    private EmisorTurnos() {
        this.ultimoNumero = 0;
        this.historial = new ArrayList<>();
    }

    public static EmisorTurnos getInstancia() {
        if (instancia == null) {
            instancia = new EmisorTurnos();
        }
        return instancia;
    }

    public int emitirSiguiente(String terminal) {
        if (terminal == null || terminal.isBlank()) {
            throw new IllegalArgumentException("El identificador de terminal es obligatorio.");
        }
        ultimoNumero++;
        historial.add(new TurnoEmitido(ultimoNumero, terminal.trim()));
        return ultimoNumero;
    }

    public int getUltimoNumeroEmitido() {
        return ultimoNumero;
    }

    public List<TurnoEmitido> getHistorial() {
        return Collections.unmodifiableList(historial);
    }
}