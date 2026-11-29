import java.util.List;

public class PantallaConsulta {

    private final CatalogoLibros catalogo = CatalogoLibros.getInstancia();

    public void mostrarCatalogo() {
        System.out.println("--- Catálogo en Pantalla de Consulta ---");
        for (Libro libro : catalogo.listarTodos()) {
            System.out.println(libro);
        }
    }

    public void mostrarBusquedaTitulo(String titulo) {
        List<Libro> encontrados = catalogo.buscarPorTitulo(titulo);
        System.out.println("Resultados por título '" + titulo + "': " + encontrados.size());
        for (Libro l : encontrados) {
            System.out.println("  " + l);
        }
    }
}