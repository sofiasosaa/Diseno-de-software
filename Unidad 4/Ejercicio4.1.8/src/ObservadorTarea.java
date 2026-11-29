public interface ObservadorTarea {
    void onCambioEstadoTarea(String tituloTarea, EstadoTarea estadoAnterior, EstadoTarea estadoNuevo);
}