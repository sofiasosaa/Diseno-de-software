import java.util.List;

public class ImportadorJSON implements ImportadorDatos {

    @Override
    public List<String> importar(String fuenteDatos) {
        String limpio = fuenteDatos.replaceAll("[{}\"]", "").trim();
        return List.of("[JSON] " + limpio);
    }
}