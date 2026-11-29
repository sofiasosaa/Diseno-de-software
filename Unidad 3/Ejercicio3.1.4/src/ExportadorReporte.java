import java.util.List;

public interface ExportadorReporte {
    String exportar(String titulo, List<String> encabezados, List<List<String>> filas);
}