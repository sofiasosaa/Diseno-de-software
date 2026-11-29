public class EtiquetaBarraEstado implements ObservadorRed {

    @Override
    public void onCambioEstadoRed(EstadoRed nuevoEstado) {
        String texto = switch (nuevoEstado) {
            case CONECTADO -> "Red local activa y estable";
            case INTERMITENTE -> "Conexión inestable, reintentando...";
            case DESCONECTADO -> "Sin conexión a la red local";
        };
        System.out.println("Barra de estado -> " + texto);
    }
}