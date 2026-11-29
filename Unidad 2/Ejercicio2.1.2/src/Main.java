public class Main {
    public static void main(String[] args) {

        // Módulo de Facturación obtiene el gestor y abre la conexión física
        GestorConexionDB dbFacturacion = GestorConexionDB.getInstancia();
        dbFacturacion.abrirConexion();
        dbFacturacion.ejecutarConsulta("SELECT * FROM facturas WHERE estado = 'PENDIENTE'");

        System.out.println("--------------------------------------------------");

        // Módulo de Inventario solicita el gestor (no abre una nueva conexión, reutiliza la existente)
        GestorConexionDB dbInventario = GestorConexionDB.getInstancia();
        dbInventario.abrirConexion();
        dbInventario.ejecutarActualizacion("UPDATE productos SET stock = stock - 1 WHERE id = 42");

        System.out.println("--------------------------------------------------");

        // Verificación de estado sincronizado e identidad de instancia
        System.out.println("¿Es exactamente el mismo gestor en memoria?: " + (dbFacturacion == dbInventario));

        // Si Facturación cierra la conexión, Inventario refleja el cambio al instante
        dbFacturacion.cerrarConexion();
        System.out.println("¿Sigue conectada la DB vista desde Inventario?: " + dbInventario.estaConectada());
    }
}