public class ProveedorPostgreSQL extends ProveedorConexion {

    private final String host;
    private final int puerto;
    private final String baseDatos;

    public ProveedorPostgreSQL(String host, int puerto, String baseDatos) {
        this.host = host;
        this.puerto = puerto;
        this.baseDatos = baseDatos;
    }

    @Override
    public ConexionBaseDatos crearConexion() {
        return new ConexionPostgreSQL(host, puerto, baseDatos);
    }
}
