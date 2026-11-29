import java.util.List;

public class PerfilEstudiante implements PerfilUsuario {

    private final String nombre;
    private final List<String> permisos = List.of("VER_CURSOS", "SUBIR_TAREAS", "COMENTAR_FORO");

    public PerfilEstudiante(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String getRol() {
        return "Estudiante";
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