public class ProcesadorTarjeta extends ProcesadorOrdenPago {

    @Override
    protected double montoMinimo() {
        return 1000.0;
    }

    @Override
    protected PasarelaCobro crearPasarela() {
        return new CobroTarjetaCredito();
    }
}