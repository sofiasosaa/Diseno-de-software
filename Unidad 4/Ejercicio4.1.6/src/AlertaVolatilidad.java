public class AlertaVolatilidad implements ObservadorCotizacion {

    private final double umbralPorcentaje;

    public AlertaVolatilidad(double umbralPorcentaje) {
        this.umbralPorcentaje = umbralPorcentaje;
    }

    @Override
    public void onNuevaCotizacion(CotizacionAccion c) {
        if (Math.abs(c.variacionPorcentual()) >= umbralPorcentaje) {
            System.out.printf("[ALERTA VOLATILIDAD] %s varió %+.2f%% (umbral %.2f%%)%n",
                    c.simbolo(), c.variacionPorcentual(), umbralPorcentaje);
        }
    }
}