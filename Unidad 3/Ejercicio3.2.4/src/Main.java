public class Main {
    public static void main(String[] args) {
        FabricaComprobantesVenta fabricaFactura = new FabricaFacturaPDF();
        System.out.println(fabricaFactura.emitirComprobante("0001-00000412", "Servicio de consultoría", 50000.0));

        System.out.println();

        FabricaComprobantesVenta fabricaTicket = new FabricaTicketCaja();
        System.out.println(fabricaTicket.emitirComprobante("TK-889", "Compra en mostrador", 12000.0));
    }
}