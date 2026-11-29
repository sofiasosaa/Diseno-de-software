public interface PasarelaCobro {
    ComprobantePago cobrar(String ordenId, double monto);
}