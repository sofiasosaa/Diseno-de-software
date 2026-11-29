public interface ConexionBaseDatos {
    String ejecutarConsultaPrueba(String sql);
    void cerrar();
}