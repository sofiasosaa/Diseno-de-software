public class GeneradorReportePDF extends GeneradorReportesFinancieros {

    @Override
    protected ExportadorReporte crearExportador() {
        return new ExportadorPDF();
    }
}