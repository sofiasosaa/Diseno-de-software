public class TablaConversionDivisas implements ObservadorDivisa {

    @Override
    public void onActualizacionDivisa(CotizacionDivisa c) {
        System.out.printf("[Tabla Conversión] 100 %s = %.2f ARS (previo: %.2f)%n",
                c.divisa(), c.valorActual() * 100.0, c.valorAnterior() * 100.0);
    }
}