public class ProcesadorTransferencia extends ProcesadorOrdenPago {

    @Override
    protected double montoMinimo() {
        return 500.0;
    }

    @Override
    protected PasarelaCobro crearPasarela() {
        return new CobroTransferencia();
    }
}