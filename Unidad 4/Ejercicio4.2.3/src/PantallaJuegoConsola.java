public class PantallaJuegoConsola implements ObservadorPuntuacion {

    @Override
    public void onPuntuacionCambiada(int puntuacionActual, String motivo) {
        System.out.println("[PANTALLA] SCORE: " + puntuacionActual + " pts (" + motivo + ")");
    }
}