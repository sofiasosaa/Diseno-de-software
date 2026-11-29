public class CobroMonederoDigital implements PasarelaCobro {

    @Override
    public ComprobantePago cobrar(String ordenId, double monto) {
        double comision = 150.0;
        return new ComprobantePago("Monedero Digital", monto, monto + comision,
                "Orden " + ordenId + " (comisión fija: $" + comision + ")");
    }
}