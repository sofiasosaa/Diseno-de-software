public class CobroTransferencia implements PasarelaCobro {

    @Override
    public ComprobantePago cobrar(String ordenId, double monto) {
        return new ComprobantePago("Transferencia Bancaria", monto, monto,
                "Orden " + ordenId + " (sin recargo)");
    }
}