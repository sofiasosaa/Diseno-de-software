import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

public class AuditorArchivo implements OyenteAuditoriaEmpleado {

    private final Path archivoBitacora;

    public AuditorArchivo(String rutaArchivo) {
        this.archivoBitacora = Path.of(rutaArchivo);
    }

    @Override
    public void registrarEvento(String tipoOperacion, String detalleEmpleado) {
        String linea = LocalDateTime.now() + " | " + tipoOperacion + " | " + detalleEmpleado + System.lineSeparator();
        try {
            Files.writeString(archivoBitacora, linea, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            System.out.println("[AUDITORÍA ARCHIVO -> " + archivoBitacora + "] Escrito: " + tipoOperacion);
        } catch (IOException e) {
            System.err.println("Error al escribir bitácora: " + e.getMessage());
        }
    }
}