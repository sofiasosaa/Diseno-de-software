public class ProcesadorMonedero extends ProcesadorOrdenPago {

    @Override
    protected double montoMinimo() {
        return 300.0;
    }

    @Override
    protected PasarelaCobro crearPasarela() {
        return new CobroMonederoDigital();
    }
}