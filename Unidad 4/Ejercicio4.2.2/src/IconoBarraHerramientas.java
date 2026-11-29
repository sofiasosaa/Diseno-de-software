public class IconoBarraHerramientas implements ObservadorRed {

    @Override
    public void onCambioEstadoRed(EstadoRed nuevoEstado) {
        String icono = switch (nuevoEstado) {
            case CONECTADO -> "[ICONO: WIFI_VERDE]";
            case INTERMITENTE -> "[ICONO: WIFI_AMARILLO]";
            case DESCONECTADO -> "[ICONO: RED_ROJA_TACHADA]";
        };
        System.out.println("Barra de herramientas -> " + icono);
    }
}