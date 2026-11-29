public class TablaResumenAcciones implements ObservadorCotizacion {

    @Override
    public void onNuevaCotizacion(CotizacionAccion c) {
        System.out.printf("[Tabla Resumen] %s | Anterior: $%.2f | Actual: $%.2f%n",
                c.simbolo(), c.precioAnterior(), c.precioActual());
    }
}