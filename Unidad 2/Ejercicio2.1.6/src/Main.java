public class Main {
    public static void main(String[] args) {

        // Dos "vistas" distintas de la aplicación piden el gestor
        GestorTemas vistaPrincipal = GestorTemas.getInstance();
        GestorTemas vistaConfiguracion = GestorTemas.getInstance();

        System.out.println("¿Misma instancia? " + (vistaPrincipal == vistaConfiguracion));

        // Estado inicial
        System.out.println("Tema inicial: " + vistaPrincipal.getTema());
        System.out.println("Fondo: " + vistaPrincipal.getColorFondo()
                + " | Texto: " + vistaPrincipal.getColorTexto());

        // La vista de configuración cambia el tema
        vistaConfiguracion.setTema(GestorTemas.Tema.OSCURO);

        // La vista principal ve el cambio de inmediato (mismo objeto)
        System.out.println("Tema desde vista principal: " + vistaPrincipal.getTema());
        System.out.println("Fondo: " + vistaPrincipal.getColorFondo()
                + " | Texto: " + vistaPrincipal.getColorTexto());

        // Alternar de nuevo
        vistaPrincipal.alternarTema();
        System.out.println("Tema desde vista configuración: " + vistaConfiguracion.getTema());
        System.out.println("Fondo: " + vistaConfiguracion.getColorFondo()
                + " | Texto: " + vistaConfiguracion.getColorTexto());
    }
}