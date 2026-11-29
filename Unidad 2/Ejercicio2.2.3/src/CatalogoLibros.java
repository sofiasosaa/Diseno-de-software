import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CatalogoLibros {

    private static CatalogoLibros instancia;
    private final Map<String, Libro> librosPorCodigo;

    private CatalogoLibros() {
        this.librosPorCodigo = new LinkedHashMap<>();
    }

    public static CatalogoLibros getInstancia() {
        if (instancia == null) {
            instancia = new CatalogoLibros();
        }
        return instancia;
    }

    public void agregarLibro(String codigo, String titulo, String autor, int cantidadEjemplares) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio.");
        }
        String clave = codigo.trim();
        if (librosPorCodigo.containsKey(clave)) {
            throw new IllegalArgumentException("Ya existe un libro con el código: " + clave);
        }
        Libro nuevo = new Libro(clave, titulo, autor, cantidadEjemplares);
        librosPorCodigo.put(clave, nuevo);
    }

    public void actualizarCantidad(String codigo, int nuevaCantidad) {
        if (nuevaCantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa.");
        }
        Libro libro = librosPorCodigo.get(codigo);
        if (libro == null) {
            throw new IllegalArgumentException("No se encontró el libro con código: " + codigo);
        }
        libro.setCantidadEjemplares(nuevaCantidad);
    }

    public List<Libro> buscarPorTitulo(String texto) {
        String filtro = texto == null ? "" : texto.trim().toLowerCase();
        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : librosPorCodigo.values()) {
            if (libro.getTitulo().toLowerCase().contains(filtro)) {
                resultado.add(libro);
            }
        }
        return Collections.unmodifiableList(resultado);
    }

    public List<Libro> buscarPorAutor(String texto) {
        String filtro = texto == null ? "" : texto.trim().toLowerCase();
        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : librosPorCodigo.values()) {
            if (libro.getAutor().toLowerCase().contains(filtro)) {
                resultado.add(libro);
            }
        }
        return Collections.unmodifiableList(resultado);
    }

    public List<Libro> listarTodos() {
        return Collections.unmodifiableList(new ArrayList<>(librosPorCodigo.values()));
    }
}