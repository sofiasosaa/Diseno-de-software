public class Main {
    public static void main(String[] args) {
        ServicioEmpleados servicio = new ServicioEmpleados();
        OyenteAuditoriaEmpleado consola = new AuditorConsola();
        OyenteAuditoriaEmpleado archivo = new AuditorArchivo("auditoria_empleados.log");

        servicio.suscribirAuditor(consola);
        servicio.suscribirAuditor(archivo);

        servicio.darAltaEmpleado("EMP-01", "Valeria Paz");
        servicio.modificarEmpleado("EMP-01", "Cambio de sector a Finanzas");

        servicio.desuscribirAuditor(archivo);
        servicio.darBajaEmpleado("EMP-01", "Valeria Paz");
    }
}