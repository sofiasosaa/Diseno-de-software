public class PasarelaFalsa implements ProcesadorPagos {

    private double ultimoMonto;

    @Override
    public boolean pagar(String cliente, double monto) {
        ultimoMonto = monto;
        System.out.println("[FALSA] Simulando cobro de $" + monto + " a " + cliente);
        return true;
    }

    public double getUltimoMonto() {
        return ultimoMonto;
    }
}