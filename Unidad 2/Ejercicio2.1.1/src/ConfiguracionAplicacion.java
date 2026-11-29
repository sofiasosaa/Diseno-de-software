import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class ConfiguracionAplicacion {

    private static volatile ConfiguracionAplicacion instancia;
    private final Map<String, String> propiedades;

    private ConfiguracionAplicacion() {
        this.propiedades = cargarPropiedadesIniciales();
    }

    public static ConfiguracionAplicacion getInstancia() {
        if (instancia == null) {
            synchronized (ConfiguracionAplicacion.class) {
                if (instancia == null) {
                    instancia = new ConfiguracionAplicacion();
                }
            }
        }
        return instancia;
    }

    private Map<String, String> cargarPropiedadesIniciales() {
        Map<String, String> valores = new HashMap<>();
        valores.put("app.nombre", "SistemaModular");
        valores.put("app.entorno", "produccion");
        valores.put("app.timeoutSegundos", "30");

        Path archivoExterno = Path.of("config.properties");
        if (Files.exists(archivoExterno)) {
            Properties props = new Properties();
            try (InputStream entrada = Files.newInputStream(archivoExterno)) {
                props.load(entrada);
                for (String clave : props.stringPropertyNames()) {
                    valores.put(clave, props.getProperty(clave));
                }
            } catch (IOException e) {
                System.err.println("Aviso: no se pudo leer config.properties, se usan valores base (" + e.getMessage() + ")");
            }
        }

        return Collections.unmodifiableMap(valores);
    }

    public String obtenerValor(String clave) {
        return propiedades.get(clave);
    }

    public String obtenerValorO(String clave, String valorPorDefecto) {
        return propiedades.getOrDefault(clave, valorPorDefecto);
    }

    public Map<String, String> obtenerTodas() {
        return propiedades;
    }
}
