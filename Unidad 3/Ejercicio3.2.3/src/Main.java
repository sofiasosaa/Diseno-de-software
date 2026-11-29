public class Main {
    public static void main(String[] args) {
        CreadorAlertas consola = new CreadorAlertaConsola();
        consola.notificarIncidente("CPU por encima del 90% en nodo-01");

        CreadorAlertas archivo = new CreadorAlertaArchivo("alertas_servidor.log");
        archivo.notificarIncidente("Disco al 95% de capacidad en /var");
    }
}