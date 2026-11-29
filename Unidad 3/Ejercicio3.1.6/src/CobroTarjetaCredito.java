public class CobroTarjetaCredito implements PasarelaCobro {

    @Override
    public ComprobantePago cobrar(String ordenId, double monto) {
        double recargo = monto * 0.05;
        return new ComprobantePago("Tarjeta de Crédito", monto, monto + recargo,
                "Orden " + ordenId + " (recargo 5%: $" + recargo + ")");
    }
}