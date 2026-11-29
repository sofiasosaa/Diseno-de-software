import java.util.List;

public class ImportadorXML implements ImportadorDatos {

    @Override
    public List<String> importar(String fuenteDatos) {
        String limpio = fuenteDatos.replaceAll("<[^>]+>", " ").trim().replaceAll("\\s+", " ");
        return List.of("[XML] " + limpio);
    }
}