public class NotificadorCorreoTarea implements ObservadorTarea {

    @Override
    public void onCambioEstadoTarea(String tituloTarea, EstadoTarea anterior, EstadoTarea nuevo) {
        System.out.println("[Correo] Tarea '" + tituloTarea + "' pasó de " + anterior + " a " + nuevo);
    }
}