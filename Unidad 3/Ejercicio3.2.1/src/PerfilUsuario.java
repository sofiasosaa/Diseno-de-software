import java.util.List;

public interface PerfilUsuario {
    String getRol();
    List<String> getPermisos();
    void mostrarResumen();
}