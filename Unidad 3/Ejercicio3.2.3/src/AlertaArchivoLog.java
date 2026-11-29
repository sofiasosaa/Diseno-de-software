import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

public class AlertaArchivoLog implements AlertaServidor {

    private final Path rutaLog;

    public AlertaArchivoLog(String archivoLog) {
        this.rutaLog = Path.of(archivoLog);
    }

    @Override
    public void emitir(String mensaje) {
        String linea = LocalDateTime.now() + " | ALERTA | " + mensaje + System.lineSeparator();
        try {
            Files.writeString(rutaLog, linea, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            System.out.println("[LOG -> " + rutaLog + "] Registrada: " + mensaje);
        } catch (IOException e) {
            System.err.println("Error escribiendo alerta en archivo: " + e.getMessage());
        }
    }
}