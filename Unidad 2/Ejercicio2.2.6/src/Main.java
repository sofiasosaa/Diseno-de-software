import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        System.out.println("Instancias creadas antes de solicitar: "
                + ParametrosHospital.getCantidadInstanciasCreadas());

        ModuloRecepcionHospital recepcion = new ModuloRecepcionHospital();
        ModuloConsultoriosHospital consultorios = new ModuloConsultoriosHospital();

        recepcion.mostrarDatos();
        consultorios.mostrarDatos();

        recepcion.actualizarParametros("Hospital Central Universitario",
                LocalTime.of(7, 30), LocalTime.of(21, 0), 20);

        System.out.println("--- Tras modificar desde recepción ---");
        recepcion.mostrarDatos();
        consultorios.mostrarDatos();

        System.out.println("Instancias creadas en total: "
                + ParametrosHospital.getCantidadInstanciasCreadas());
    }
}
