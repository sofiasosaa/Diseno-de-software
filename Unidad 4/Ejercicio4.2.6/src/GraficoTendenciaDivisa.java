public class GraficoTendenciaDivisa implements ObservadorDivisa {

    @Override
    public void onActualizacionDivisa(CotizacionDivisa c) {
        String tendencia = c.diferenciaPorcentual() >= 0 ? "▲" : "▼";
        System.out.printf("[Gráfico Tendencia] %s %s: %.2f (%+.2f%%)%n",
                tendencia, c.divisa(), c.valorActual(), c.diferenciaPorcentual());
    }
}