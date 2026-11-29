import java.util.LinkedList;
import java.util.Queue;

public class ColaImpresion {

    // Única instancia
    private static ColaImpresion instancia;

    // La cola vive DENTRO del Singleton: private y final
    private final Queue<Documento> cola;

    // Constructor PRIVADO
    private ColaImpresion() {
        cola = new LinkedList<>();
        System.out.println("Cola de impresión inicializada.");
    }

    // Acceso global, thread-safe
    public static synchronized ColaImpresion getInstance() {
        if (instancia == null) {
            instancia = new ColaImpresion();
        }
        return instancia;
    }

    // Encolar: el documento se agrega al FINAL de la cola
    public synchronized void encolar(String nombreArchivo, String autor) {
        Documento doc = new Documento(nombreArchivo, autor);
        cola.offer(doc);
        System.out.println("[ENCOLADO] " + doc);
    }

    // Desencolar e imprimir el siguiente (el más antiguo). Devuelve false si no hay nada.
    public synchronized boolean procesarSiguiente() {
        Documento doc = cola.poll();   // saca el primero (orden FIFO) y lo elimina
        if (doc == null) {
            return false;
        }
        System.out.println("[IMPRIMIENDO] " + doc);
        return true;
    }

    // Procesar toda la cola en orden de llegada
    public synchronized void procesarTodos() {
        while (procesarSiguiente()) {
            // sigue hasta que la cola quede vacía
        }
    }

    // Consultas
    public synchronized int pendientes() {
        return cola.size();
    }

    public synchronized boolean estaVacia() {
        return cola.isEmpty();
    }
}