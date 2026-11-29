public class UsuarioStreaming implements SeguidorCanal {

    private final String usuario;

    public UsuarioStreaming(String usuario) {
        this.usuario = usuario;
    }

    @Override
    public void alSubirseVideo(VideoPublicado video) {
        System.out.println("[Alerta para @" + usuario + "] Canal '" + video.canalId()
                + "' subió: \"" + video.titulo() + "\" (" + video.duracionSegundos() + "s)");
    }
}