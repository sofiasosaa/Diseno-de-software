import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Logger {

    // Instancia única privada y estática
    private static Logger instancia;
    private static final String ARCHIVO_LOG = "sistema.log";
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
    private PrintWriter escritorArchivo;

    // Constructor privado: abre el flujo de escritura una sola vez y evita "new Logger()"
    private Logger() {
        try {
            // true = modo append (agrega al final sin borrar registros anteriores)
            FileWriter fw = new FileWriter(ARCHIVO_LOG, true);
            this.escritorArchivo = new PrintWriter(fw, true);
        } catch (IOException e) {
            System.err.println("Error crítico al inicializar el archivo de log: " + e.getMessage());
        }
    }

    // Punto de acceso único y sincronizado
    public static synchronized Logger getInstancia() {
        if (instancia == null) {
            instancia = new Logger();
        }
        return instancia;
    }

    // Método interno sincronizado para canalizar la escritura sin colisiones ni corrupción
    private synchronized void registrar(String nivel, String mensaje) {
        String marcaTiempo = LocalDateTime.now().format(FORMATO_FECHA);
        String lineaFormateada = String.format("[%s] [%s] %s", marcaTiempo, nivel, mensaje);

        // 1. Volcado ordenado a consola
        System.out.println(lineaFormateada);

        // 2. Volcado ordenado al archivo centralizado
        if (escritorArchivo != null) {
            escritorArchivo.println(lineaFormateada);
        }
    }

    // Métodos públicos por nivel de severidad
    public void info(String mensaje) {
        registrar("INFO", mensaje);
    }

    public void warning(String mensaje) {
        registrar("WARNING", mensaje);
    }

    public void error(String mensaje) {
        registrar("ERROR", mensaje);
    }

    // Cierre controlado del recurso al finalizar la aplicación
    public void cerrar() {
        if (escritorArchivo != null) {
            escritorArchivo.close();
        }
    }
}