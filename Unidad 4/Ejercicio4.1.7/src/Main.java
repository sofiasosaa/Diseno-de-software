public class Main {
    public static void main(String[] args) {
        PortalNoticias portal = new PortalNoticias();

        SuscriptorNoticias ana = new LectorPortal("Ana");
        SuscriptorNoticias bruno = new LectorPortal("Bruno");

        portal.suscribir("Tecnología", ana);
        portal.suscribir("Deportes", bruno);
        portal.suscribir("Tecnología", bruno);

        portal.publicarNoticia("Tecnología", "Nuevo estándar Java", "Mejoras en rendimiento y concurrencia.");
        portal.publicarNoticia("Deportes", "Final regional", "Gran cierre de temporada.");

        portal.cancelarSuscripcion("Tecnología", bruno);
        portal.publicarNoticia("Tecnología", "Seguridad en la nube", "Guía rápida de buenas prácticas.");
    }
}