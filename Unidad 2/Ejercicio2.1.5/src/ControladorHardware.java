public class ControladorHardware {

    // Única instancia. "final" + creación inmediata: es la forma más segura,
    // porque la instancia se crea una sola vez al cargar la clase.
    private static final ControladorHardware INSTANCIA = new ControladorHardware();

    // Estado del dispositivo simulado
    private boolean ocupado;
    private String estadoActual;
    private String ultimoComando;

    // Constructor PRIVADO: nadie puede hacer "new ControladorHardware()"
    private ControladorHardware() {
        ocupado = false;
        estadoActual = "INACTIVO";
        ultimoComando = "Ninguno";
        System.out.println("Puerto serial inicializado.");
    }

    // Acceso global: todos los módulos reciben la MISMA referencia
    public static ControladorHardware getInstance() {
        return INSTANCIA;
    }

    // Validar si el dispositivo está disponible antes de procesar una instrucción
    public synchronized boolean estaDisponible() {
        return !ocupado;
    }

    // Enviar un comando (simulado). Solo se procesa si el dispositivo está libre.
    public synchronized boolean enviarComando(String modulo, String comando) {
        if (!estaDisponible()) {
            System.out.println("[" + modulo + "] Dispositivo ocupado. Comando rechazado: " + comando);
            return false;
        }

        ocupado = true;              // se bloquea el dispositivo
        estadoActual = "EJECUTANDO";
        ultimoComando = comando;
        System.out.println("[" + modulo + "] Enviando comando: " + comando);

        // Aquí iría la comunicación real con el puerto serial.
        // Simulamos que el comando termina y el dispositivo vuelve a quedar libre.
        estadoActual = "LISTO";
        ocupado = false;
        return true;
    }

    // Marcar el dispositivo como ocupado (para simular una operación larga)
    public synchronized void ocuparDispositivo() {
        ocupado = true;
        estadoActual = "OCUPADO";
    }

    // Liberar el dispositivo
    public synchronized void liberarDispositivo() {
        ocupado = false;
        estadoActual = "LISTO";
    }

    // Leer el estado operacional actual
    public synchronized String leerEstado() {
        return estadoActual;
    }

    public synchronized String getUltimoComando() {
        return ultimoComando;
    }
}