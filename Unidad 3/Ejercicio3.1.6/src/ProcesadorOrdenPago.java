public abstract class ProcesadorOrdenPago {

    protected abstract double montoMinimo();

    protected abstract PasarelaCobro crearPasarela();

    public ComprobantePago procesarOrden(String ordenId, double monto) {
        if (monto < montoMinimo()) {
            throw new IllegalArgumentException("Monto $" + monto
                    + " inferior al mínimo requerido ($" + montoMinimo() + ")");
        }
        return crearPasarela().cobrar(ordenId, monto);
    }
}