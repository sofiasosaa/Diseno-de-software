public class ModuloEstadisticasProyecto implements ObservadorTarea {

    private int cambiosRegistrados = 0;

    @Override
    public void onCambioEstadoTarea(String tituloTarea, EstadoTarea anterior, EstadoTarea nuevo) {
        cambiosRegistrados++;
        System.out.println("[Estadísticas] Evento #" + cambiosRegistrados + " registrado para '" + tituloTarea + "' (" + nuevo + ")");
    }
}