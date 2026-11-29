public class PantallaPersonal {

    private final CatalogoLibros catalogo = CatalogoLibros.getInstancia();

    public void incorporarLibro(String codigo, String titulo, String autor, int ejemplares) {
        catalogo.agregarLibro(codigo, titulo, autor, ejemplares);
    }

    public void modificarEjemplares(String codigo, int nuevaCantidad) {
        catalogo.actualizarCantidad(codigo, nuevaCantidad);
    }
}