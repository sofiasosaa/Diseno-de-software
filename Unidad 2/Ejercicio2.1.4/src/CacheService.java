import java.util.HashMap;
import java.util.Map;

public class CacheService {

    // Única instancia (null hasta que alguien la pida: inicialización diferida)
    private static CacheService instancia;

    // Estructura interna encapsulada: private y final, nadie de afuera puede tocarla
    private final Map<String, String> cache;

    // Constructor privado
    private CacheService() {
        cache = new HashMap<>();
        System.out.println("Caché inicializada.");
    }

    // Acceso global. Se crea solo la primera vez que se llama (lazy) y es thread-safe
    public static synchronized CacheService getInstance() {
        if (instancia == null) {
            instancia = new CacheService();
        }
        return instancia;
    }

    // Almacenar: guarda un elemento nuevo. Si la clave ya existe, no lo pisa.
    public synchronized boolean guardar(String clave, String valor) {
        if (cache.containsKey(clave)) {
            return false;
        }
        cache.put(clave, valor);
        return true;
    }

    // Actualizar: solo funciona si la clave ya existe (validación)
    public synchronized boolean actualizar(String clave, String nuevoValor) {
        if (!cache.containsKey(clave)) {
            return false;
        }
        cache.put(clave, nuevoValor);
        return true;
    }

    // Recuperar: devuelve el valor o null si no existe
    public synchronized String obtener(String clave) {
        return cache.get(clave);
    }

    // Eliminar: devuelve true si existía y se eliminó
    public synchronized boolean eliminar(String clave) {
        return cache.remove(clave) != null;
    }

    // Validar existencia de una clave
    public synchronized boolean existe(String clave) {
        return cache.containsKey(clave);
    }

    // Cantidad de elementos (solo lectura)
    public synchronized int tamano() {
        return cache.size();
    }
}