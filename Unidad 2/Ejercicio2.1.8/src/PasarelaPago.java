public class PasarelaPago implements ProcesadorPagos {

    private static PasarelaPago instancia;
    private int transacciones;

    private PasarelaPago() {
        transacciones = 0;
        System.out.println("Pasarela de pago inicializada.");
    }

    public static synchronized PasarelaPago getInstance() {
        if (instancia == null) {
            instancia = new PasarelaPago();
        }
        return instancia;
    }

    @Override
    public synchronized boolean pagar(String cliente, double monto) {
        if (monto <= 0) {
            System.out.println("[PASARELA] Monto inválido para " + cliente + ": " + monto);
            return false;
        }
        transacciones++;
        System.out.println("[PASARELA] Cobrando $" + monto + " a " + cliente);
        return true;
    }

    public synchronized int getTransacciones() {
        return transacciones;
    }
}