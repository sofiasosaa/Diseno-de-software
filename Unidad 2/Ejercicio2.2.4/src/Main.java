import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        MostradorPrestamos mostrador1 = new MostradorPrestamos("Mostrador A");
        MostradorPrestamos mostrador2 = new MostradorPrestamos("Mostrador B");

        LocalDate hoy = LocalDate.of(2026, 11, 28);

        mostrador1.prestar("EJ-101", "Socio-1", hoy);
        mostrador2.prestar("EJ-101", "Socio-2", hoy);

        mostrador2.devolver("EJ-999", hoy);
        mostrador1.devolver("EJ-101", hoy);

        mostrador2.prestar("EJ-101", "Socio-2", hoy);

        System.out.println("Préstamos activos de Socio-2: "
                + GestorPrestamos.getInstancia().consultarPrestamosActivosDeSocio("Socio-2"));
    }
}
