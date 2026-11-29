import java.util.List;

public class ExportadorPDF implements ExportadorReporte {

    @Override
    public String exportar(String titulo, List<String> encabezados, List<List<String>> filas) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== PDF REPORT: ").append(titulo).append(" ===\n");
        sb.append("Columnas: ").append(String.join(" | ", encabezados)).append("\n");
        for (List<String> fila : filas) {
            sb.append("  [fila] ").append(String.join(" | ", fila)).append("\n");
        }
        sb.append("%%EOF");
        return sb.toString();
    }
}