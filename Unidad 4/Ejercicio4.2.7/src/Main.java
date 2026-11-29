public class Main {
    public static void main(String[] args) {
        GestorCanalesStreaming plataforma = new GestorCanalesStreaming();
        SeguidorCanal carla = new UsuarioStreaming("carla_dev");
        SeguidorCanal diego = new UsuarioStreaming("diego_tech");

        plataforma.suscribir("CodeLab", carla);
        plataforma.suscribir("CodeLab", diego);
        plataforma.suscribir("GamingArena", diego);

        plataforma.publicarVideo("CodeLab", "Patrones de diseño en Java", 940);
        plataforma.publicarVideo("GamingArena", "Torneo de fin de semana", 1500);

        plataforma.cancelarSuscripcion("CodeLab", diego);
        plataforma.publicarVideo("CodeLab", "Introducción a streams", 620);
    }
}