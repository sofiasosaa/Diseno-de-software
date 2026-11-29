public class Main {
    public static void main(String[] args) {

        // Componente de Autenticación registra eventos usando la referencia única
        Logger logAuth = Logger.getInstancia();
        logAuth.info("Inicio del servicio de autenticación.");
        logAuth.warning("Intento de acceso fallido para el usuario 'admin' desde IP 192.168.1.15.");

        // Componente de Pagos obtiene el Logger (recibe exactamente la misma instancia y flujo de archivo)
        Logger logPagos = Logger.getInstancia();
        logPagos.info("Procesando transacción #9842.");
        logPagos.error("Timeout al conectar con la pasarela bancaria externa.");

        // Verificación de que ambos componentes comparten el mismo objeto único en memoria
        System.out.println("--------------------------------------------------");
        System.out.println("¿Ambos componentes usan exactamente el mismo Logger?: " + (logAuth == logPagos));

        // Cierre limpio del flujo compartido
        logAuth.cerrar();
    }
}