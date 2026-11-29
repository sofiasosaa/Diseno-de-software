public class GestorTemas {

    // Los dos temas posibles
    public enum Tema {
        CLARO, OSCURO
    }

    // Única instancia (null hasta que alguien la pida)
    private static GestorTemas instancia;

    // Estado global del tema y colores: private, solo se tocan con métodos
    private Tema temaActual;
    private String colorFondo;
    private String colorTexto;

    // Constructor PRIVADO
    private GestorTemas() {
        temaActual = Tema.CLARO;
        aplicarColores();
        System.out.println("Gestor de temas inicializado.");
    }

    // Acceso global: todas las vistas reciben la MISMA instancia
    public static synchronized GestorTemas getInstance() {
        if (instancia == null) {
            instancia = new GestorTemas();
        }
        return instancia;
    }

    // Método interno que define los colores según el tema (nadie de afuera lo llama)
    private void aplicarColores() {
        if (temaActual == Tema.CLARO) {
            colorFondo = "#FFFFFF";
            colorTexto = "#000000";
        } else {
            colorFondo = "#1E1E1E";
            colorTexto = "#FFFFFF";
        }
    }

    // Cambiar el tema activo (y con él, los colores)
    public synchronized void setTema(Tema nuevoTema) {
        this.temaActual = nuevoTema;
        aplicarColores();
    }

    // Alternar entre claro y oscuro
    public synchronized void alternarTema() {
        if (temaActual == Tema.CLARO) {
            setTema(Tema.OSCURO);
        } else {
            setTema(Tema.CLARO);
        }
    }

    // Consultas (solo lectura)
    public synchronized Tema getTema() {
        return temaActual;
    }

    public synchronized String getColorFondo() {
        return colorFondo;
    }

    public synchronized String getColorTexto() {
        return colorTexto;
    }
}