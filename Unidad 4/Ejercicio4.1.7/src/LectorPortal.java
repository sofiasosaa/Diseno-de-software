public class LectorPortal implements SuscriptorNoticias {

    private final String nombre;

    public LectorPortal(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void recibirNoticia(Noticia noticia) {
        System.out.println("[Bandeja de " + nombre + "] (" + noticia.categoria() + ") "
                + noticia.titulo() + " - " + noticia.resumen());
    }
}