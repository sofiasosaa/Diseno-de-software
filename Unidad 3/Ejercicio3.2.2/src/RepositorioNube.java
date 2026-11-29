import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class RepositorioNube implements RepositorioArchivos {

    private final String bucket;
    private final String region;
    private final Map<String, byte[]> objetosNube = new HashMap<>();

    public RepositorioNube(String bucket, String region) {
        this.bucket = bucket;
        this.region = region;
    }

    @Override
    public void guardar(String nombreArchivo, byte[] contenido) {
        objetosNube.put(nombreArchivo, contenido);
        System.out.println("[Nube (" + region + ") -> s3://" + bucket + "] Subido '" + nombreArchivo + "'");
    }

    @Override
    public byte[] recuperar(String nombreArchivo) {
        byte[] datos = objetosNube.getOrDefault(nombreArchivo, new byte[0]);
        System.out.println("[Nube (" + region + ") -> s3://" + bucket + "] Descargado '" + nombreArchivo + "': " + new String(datos, StandardCharsets.UTF_8));
        return datos;
    }
}