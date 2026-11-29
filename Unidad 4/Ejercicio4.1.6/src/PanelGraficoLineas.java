public class PanelGraficoLineas implements ObservadorCotizacion {

    @Override
    public void onNuevaCotizacion(CotizacionAccion c) {
        System.out.printf("[Gráfico Líneas] %s: $%.2f (%+.2f%%)%n",
                c.simbolo(), c.precioActual(), c.variacionPorcentual());
    }
}