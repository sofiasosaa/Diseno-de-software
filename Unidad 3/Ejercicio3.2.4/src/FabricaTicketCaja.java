public class FabricaTicketCaja extends FabricaComprobantesVenta {

    @Override
    protected GeneradorComprobanteVenta crearGenerador() {
        return new TicketSimplificadoCaja();
    }
}