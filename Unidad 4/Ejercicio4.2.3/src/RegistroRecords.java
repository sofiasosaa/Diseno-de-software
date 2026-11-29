public class RegistroRecords implements ObservadorPuntuacion {

    private int mejorPuntaje = 0;

    @Override
    public void onPuntuacionCambiada(int puntuacionActual, String motivo) {
        if (puntuacionActual > mejorPuntaje) {
            mejorPuntaje = puntuacionActual;
        }
        System.out.println("[RÉCORDS] Puntaje actual: " + puntuacionActual + " | Máximo histórico: " + mejorPuntaje);
    }
}