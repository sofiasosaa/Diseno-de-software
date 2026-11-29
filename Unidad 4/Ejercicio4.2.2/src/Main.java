public class Main {
    public static void main(String[] args) {
        MonitorRedLocal monitor = new MonitorRedLocal();
        monitor.suscribir(new IconoBarraHerramientas());
        monitor.suscribir(new EtiquetaBarraEstado());

        monitor.cambiarEstado(EstadoRed.CONECTADO);
        System.out.println();
        monitor.cambiarEstado(EstadoRed.INTERMITENTE);
        System.out.println();
        monitor.cambiarEstado(EstadoRed.DESCONECTADO);
    }
}