import java.util.Arrays;
import java.util.List;

public class ImportadorCSV implements ImportadorDatos {

    @Override
    public List<String> importar(String fuenteDatos) {
        return Arrays.stream(fuenteDatos.split(","))
                .map(String::trim)
                .map(campo -> "[CSV] " + campo)
                .toList();
    }
}