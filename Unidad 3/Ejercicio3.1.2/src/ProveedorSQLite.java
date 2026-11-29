public class ProveedorSQLite extends ProveedorConexion {

    private final String archivo;

    public ProveedorSQLite(String archivo) {
        this.archivo = archivo;
    }

    @Override
    public ConexionBaseDatos crearConexion() {
        return new ConexionSQLite(archivo);
    }
}
