public abstract class ProveedorConexion {

    public abstract ConexionBaseDatos crearConexion();

    public void probarConexion() {
        ConexionBaseDatos conexion = crearConexion();
        System.out.println(conexion.ejecutarConsultaPrueba("SELECT 1"));
        conexion.cerrar();
    }
}
