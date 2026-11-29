public class ConexionPostgreSQL implements ConexionBaseDatos {

    private final String host;
    private final int puerto;
    private final String baseDatos;

    public ConexionPostgreSQL(String host, int puerto, String baseDatos) {
        this.host = host;
        this.puerto = puerto;
        this.baseDatos = baseDatos;
    }

    @Override
    public String ejecutarConsultaPrueba(String sql) {
        return "[PostgreSQL -> " + host + ":" + puerto + "/" + baseDatos + "] Resultado de '" + sql + "': OK";
    }

    @Override
    public void cerrar() {
        System.out.println("Cerrando conexión PostgreSQL en " + host + ":" + puerto);
    }
}