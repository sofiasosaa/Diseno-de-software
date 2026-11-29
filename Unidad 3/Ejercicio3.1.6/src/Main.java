public class Main {
    public static void main(String[] args) {
        ProcesadorOrdenPago tarjeta = new ProcesadorTarjeta();
        System.out.println(tarjeta.procesarOrden("ORD-501", 20000.0));

        ProcesadorOrdenPago transferencia = new ProcesadorTransferencia();
        System.out.println(transferencia.procesarOrden("ORD-502", 12500.0));

        ProcesadorOrdenPago monedero = new ProcesadorMonedero();
        System.out.println(monedero.procesarOrden("ORD-503", 5000.0));
    }
}
