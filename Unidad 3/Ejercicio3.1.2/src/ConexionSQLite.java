public class ConexionSQLite implements ConexionBaseDatos {

    private final String rutaArchivo;

    public ConexionSQLite(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public String ejecutarConsultaPrueba(String sql) {
        return "[SQLite -> " + rutaArchivo + "] Resultado de '" + sql + "': OK (1 fila)";
    }

    @Override
    public void cerrar() {
        System.out.println("Cerrando conexión local SQLite: " + rutaArchivo);
    }
}