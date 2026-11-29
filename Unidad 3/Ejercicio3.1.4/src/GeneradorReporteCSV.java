public class GeneradorReporteCSV extends GeneradorReportesFinancieros {

    @Override
    protected ExportadorReporte crearExportador() {
        return new ExportadorCSV();
    }
}