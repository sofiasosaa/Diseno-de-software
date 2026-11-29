public class CreadorPerfilDocente extends CreadorPerfil {

    @Override
    protected PerfilUsuario crearPerfil(String nombre) {
        return new PerfilDocente(nombre);
    }
}