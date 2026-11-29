public class Main {
    public static void main(String[] args) {
        MercadoBursatil mercado = new MercadoBursatil();
        mercado.suscribir(new PanelGraficoLineas());
        mercado.suscribir(new TablaResumenAcciones());
        mercado.suscribir(new AlertaVolatilidad(3.0));

        mercado.actualizarCotizacion("GGAL", 4200.0);
        mercado.actualizarCotizacion("GGAL", 4410.0);
        mercado.actualizarCotizacion("YPFD", 28500.0);
    }
}