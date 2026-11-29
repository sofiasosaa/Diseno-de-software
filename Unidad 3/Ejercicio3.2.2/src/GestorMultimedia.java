import java.nio.charset.StandardCharsets;

public class GestorMultimedia {

    private final RepositorioArchivos repositorio;

    public GestorMultimedia(FabricaRepositorio fabrica) {
        this.repositorio = fabrica.crearRepositorio();
    }

    public void procesarArchivo(String nombre, String texto) {
        repositorio.guardar(nombre, texto.getBytes(StandardCharsets.UTF_8));
        repositorio.recuperar(nombre);
    }
}