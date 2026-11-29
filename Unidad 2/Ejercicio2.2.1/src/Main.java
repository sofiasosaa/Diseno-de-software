public class Main {
    public static void main(String[] args) {
        ModuloPrestamos prestamos = new ModuloPrestamos();
        ModuloConsultas consultas = new ModuloConsultas();

        System.out.println("Misma instancia en ambos módulos: "
                + (prestamos.getConfiguracion() == consultas.getConfiguracion()));

        prestamos.mostrarResumen();
        consultas.mostrarParametros();

        prestamos.actualizarPolitica("Biblioteca Municipal San Martín", 5, 21);

        System.out.println("--- Después de actualizar ---");
        prestamos.mostrarResumen();
        consultas.mostrarParametros();
    }
}