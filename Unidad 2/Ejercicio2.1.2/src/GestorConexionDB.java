public class GestorConexionDB {

    // Instancia única privada y estática
    private static GestorConexionDB instancia;
    private boolean conectada;
    private String urlBaseDatos;

    // Constructor privado: evita la instanciación libre desde afuera
    private GestorConexionDB() {
        this.urlBaseDatos = "jdbc:mysql://localhost:3306/sistema_produccion";
        this.conectada = false;
    }

    // Punto de acceso global (con sincronización básica para mantener consistencia)
    public static synchronized GestorConexionDB getInstancia() {
        if (instancia == null) {
            instancia = new GestorConexionDB();
        }
        return instancia;
    }

    // Simula la apertura de una única conexión física
    public void abrirConexion() {
        if (!conectada) {
            System.out.println(">>> Abriendo conexión física costosa a: " + urlBaseDatos + "...");
            conectada = true;
            System.out.println(">>> Conexión establecida y activa.");
        } else {
            System.out.println("[Info] La conexión ya se encuentra abierta. Reutilizando canal activo.");
        }
    }

    // Operación genérica de consulta
    public void ejecutarConsulta(String sql) {
        if (conectada) {
            System.out.println("[SELECT] Ejecutando consulta sobre canal único: " + sql);
        } else {
            System.out.println("[Error] No hay conexión activa para ejecutar la consulta.");
        }
    }

    // Operación genérica de actualización
    public void ejecutarActualizacion(String sql) {
        if (conectada) {
            System.out.println("[UPDATE/INSERT] Ejecutando actualización sobre canal único: " + sql);
        } else {
            System.out.println("[Error] No hay conexión activa para ejecutar la actualización.");
        }
    }

    // Cierra la conexión física compartida
    public void cerrarConexion() {
        if (conectada) {
            System.out.println(">>> Cerrando conexión física a la base de datos...");
            conectada = false;
        } else {
            System.out.println("[Info] La conexión ya estaba cerrada.");
        }
    }

    public boolean estaConectada() {
        return conectada;
    }
}