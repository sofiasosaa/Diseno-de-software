public class Main {
    public static void main(String[] args) {
        String motorConfigurado = "POSTGRES"; // Probar cambiar a "SQLITE"

        ProveedorConexion proveedor = resolverProveedor(motorConfigurado);
        proveedor.probarConexion();
    }

    private static ProveedorConexion resolverProveedor(String motor) {
        return switch (motor.toUpperCase()) {
            case "SQLITE" -> new ProveedorSQLite("datos_locales.db");
            case "POSTGRES" -> new ProveedorPostgreSQL("localhost", 5432, "gestion_db");
            default -> throw new IllegalArgumentException("Motor no soportado: " + motor);
        };
    }
}