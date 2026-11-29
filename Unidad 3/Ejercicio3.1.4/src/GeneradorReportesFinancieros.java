import java.util.List;

public abstract class GeneradorReportesFinancieros {

    public final String generarReporte(String titulo, List<String> encabezados, List<List<String>> filas) {
        validarDatosFinancieros(titulo, encabezados, filas);
        ExportadorReporte exportador = crearExportador();
        return exportador.exportar(titulo, encabezados, filas);
    }

    protected void validarDatosFinancieros(String titulo, List<String> encabezados, List<List<String>> filas) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título del reporte financiero es obligatorio.");
        }
        if (encabezados == null || encabezados.isEmpty()) {
            throw new IllegalArgumentException("Debe indicar al menos un encabezado.");
        }
        if (filas == null || filas.isEmpty()) {
            throw new IllegalArgumentException("El reporte debe contener datos tabulares.");
        }
        int cols = encabezados.size();
        for (List<String> fila : filas) {
            if (fila == null || fila.size() != cols) {
                throw new IllegalArgumentException("Cada fila debe coincidir con la cantidad de encabezados (" + cols + ").");
            }
        }
    }

    protected abstract ExportadorReporte crearExportador();
}