import java.util.List;

public class ProcesadorImportacion {

    private final CreadorImportador creador;

    public ProcesadorImportacion(CreadorImportador creador) {
        if (creador == null) {
            throw new IllegalArgumentException("El creador de importador no puede ser nulo.");
        }
        this.creador = creador;
    }

    public void ejecutarImportacion(String datos) {
        ImportadorDatos importador = creador.crearImportador();
        List<String> registros = importador.importar(datos);
        registros.forEach(System.out::println);
    }
}