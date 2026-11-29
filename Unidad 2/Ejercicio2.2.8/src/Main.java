import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        LibroMovimientosInsumos libro = LibroMovimientosInsumos.getInstancia();
        LocalDate hoy = LocalDate.of(2026, 11, 28);

        libro.registrarEntrada("INS-GUANTES", 100, "Depósito", hoy);
        libro.registrarSalida("INS-GUANTES", 25, "Consultorios", hoy);
        libro.registrarSalida("INS-GUANTES", 30, "Laboratorio", hoy);

        System.out.println("Saldo INS-GUANTES: " + libro.calcularSaldo("INS-GUANTES"));
        System.out.println("--- Movimientos de Laboratorio ---");
        for (MovimientoInsumo m : libro.filtrarPorSector("Laboratorio")) {
            System.out.println(m);
        }

        try {
            libro.registrarSalida("INS-GUANTES", 999, "Consultorios", hoy);
        } catch (IllegalStateException e) {
            System.out.println("Salida rechazada correctamente: " + e.getMessage());
        }
    }
}