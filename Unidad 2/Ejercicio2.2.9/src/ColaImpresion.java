import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

public class ColaImpresion {

    private static volatile ColaImpresion instancia;
    private final Deque<DocumentoImpresion> pendientes;
    private final List<DocumentoImpresion> procesados;

    private ColaImpresion() {
        this.pendientes = new ArrayDeque<>();
        this.procesados = new ArrayList<>();
    }

    public static ColaImpresion getInstancia() {
        if (instancia == null) {
            synchronized (ColaImpresion.class) {
                if (instancia == null) {
                    instancia = new ColaImpresion();
                }
            }
        }
        return instancia;
    }

    public synchronized void encolar(DocumentoImpresion documento) {
        if (documento == null) {
            throw new IllegalArgumentException("El documento no puede ser nulo.");
        }
        pendientes.addLast(documento);
    }

    public synchronized DocumentoImpresion procesarSiguiente() {
        DocumentoImpresion doc = pendientes.pollFirst();
        if (doc != null) {
            procesados.add(doc);
            System.out.println("Imprimiendo en orden -> " + doc);
        }
        return doc;
    }

    public synchronized int procesarTodosPendientes() {
        int count = 0;
        while (procesarSiguiente() != null) {
            count++;
        }
        return count;
    }

    public synchronized List<DocumentoImpresion> getInformeProcesados() {
        return Collections.unmodifiableList(new ArrayList<>(procesados));
    }
}