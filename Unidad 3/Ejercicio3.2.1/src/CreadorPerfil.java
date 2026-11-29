public abstract class CreadorPerfil {

    public PerfilUsuario registrarUsuario(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de usuario es obligatorio.");
        }
        PerfilUsuario perfil = crearPerfil(nombre.trim());
        perfil.mostrarResumen();
        return perfil;
    }

    protected abstract PerfilUsuario crearPerfil(String nombre);
}