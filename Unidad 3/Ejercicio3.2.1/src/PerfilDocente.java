import java.util.List;

public class PerfilDocente implements PerfilUsuario {

    private final String nombre;
    private final List<String> permisos = List.of("CREAR_CURSOS", "CALIFICAR_ENTREGAS", "PUBLICAR_ANUNCIOS", "COMENTAR_FORO");

    public PerfilDocente(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String getRol() {
        return "Docente";
    }

    @Override
    public List<String> getPermisos() {
        return permisos;
    }

    @Override
    public void mostrarResumen() {
        System.out.println("Usuario: " + nombre + " | Rol: " + getRol() + " | Permisos: " + permisos);
    }
}