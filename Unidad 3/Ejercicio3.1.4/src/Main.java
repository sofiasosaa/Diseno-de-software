import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> encabezados = List.of("Cuenta", "Debe", "Haber");
        List<List<String>> filas = List.of(
                List.of("Caja", "150000.00", "0.00"),
                List.of("Ventas", "0.00", "150000.00")
        );

        GeneradorReportesFinancieros pdf = new GeneradorReportePDF();
        System.out.println(pdf.generarReporte("Balance Mensual Noviembre", encabezados, filas));

        System.out.println();

        GeneradorReportesFinancieros csv = new GeneradorReporteCSV();
        System.out.println(csv.generarReporte("Balance Mensual Noviembre", encabezados, filas));
    }
}