public class Main {
    public static void main(String[] args) {
        TareaProyecto tarea = new TareaProyecto("Diseñar API de pagos");
        tarea.agregarObservador(new NotificadorCorreoTarea());
        tarea.agregarObservador(new ModuloEstadisticasProyecto());

        tarea.cambiarEstado(EstadoTarea.EN_PROGRESO);
        tarea.cambiarEstado(EstadoTarea.COMPLETADA);
    }
}