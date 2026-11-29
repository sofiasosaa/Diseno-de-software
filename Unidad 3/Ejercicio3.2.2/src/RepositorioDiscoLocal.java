import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class RepositorioDiscoLocal implements RepositorioArchivos {

    private final String carpetaBase;
    private final Map<String, byte[]> archivosSimulados = new HashMap<>();

    public RepositorioDiscoLocal(String carpetaBase) {
        this.carpetaBase = carpetaBase;
    }

    @Override
    public void guardar(String nombreArchivo, byte[] contenido) {
        archivosSimulados.put(nombreArchivo, contenido);
        System.out.println("[Disco Local -> " + carpetaBase + "] Guardado '" + nombreArchivo + "' (" + contenido.length + " bytes)");
    }

    @Override
    public byte[] recuperar(String nombreArchivo) {
        byte[] datos = archivosSimulados.getOrDefault(nombreArchivo, new byte[0]);
        System.out.println("[Disco Local -> " + carpetaBase + "] Recuperado '" + nombreArchivo + "': " + new String(datos, StandardCharsets.UTF_8));
        return datos;
    }
}