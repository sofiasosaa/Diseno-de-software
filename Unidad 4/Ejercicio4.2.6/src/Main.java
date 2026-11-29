public class Main {
    public static void main(String[] args) {
        MesaCambioDivisas mesa = new MesaCambioDivisas();
        mesa.suscribir(new GraficoTendenciaDivisa());
        mesa.suscribir(new TablaConversionDivisas());
        mesa.suscribir(new AlarmaLimiteDivisa(1200.0));

        mesa.registrarCotizacion("USD", 1150.0);
        mesa.registrarCotizacion("USD", 1210.0);
        mesa.registrarCotizacion("EUR", 1280.0);
    }
}