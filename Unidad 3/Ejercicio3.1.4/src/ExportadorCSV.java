import java.util.List;

public class ExportadorCSV implements ExportadorReporte {

    @Override
    public String exportar(String titulo, List<String> encabezados, List<List<String>> filas) {
        StringBuilder sb = new StringBuilder();
        sb.append("# ").append(titulo).append("\n");
        sb.append(String.join(",", encabezados)).append("\n");
        for (List<String> fila : filas) {
            sb.append(String.join(",", fila)).append("\n");
        }
        return sb.toString().trim();
    }
}