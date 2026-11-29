public class CreadorPerfilEstudiante extends CreadorPerfil {

    @Override
    protected PerfilUsuario crearPerfil(String nombre) {
        return new PerfilEstudiante(nombre);
    }
}