public interface RepositorioArchivos {
    void guardar(String nombreArchivo, byte[] contenido);
    byte[] recuperar(String nombreArchivo);
}