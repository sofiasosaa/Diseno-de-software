public class FabricaFacturaPDF extends FabricaComprobantesVenta {

    @Override
    protected GeneradorComprobanteVenta crearGenerador() {
        return new FacturaEstandarPDF();
    }
}