public class ServicioRespaldo {

    private final CreadorCompresor creadorCompresor;

    public ServicioRespaldo(CreadorCompresor creadorCompresor) {
        if (creadorCompresor == null) {
            throw new IllegalArgumentException("El creador de compresor no puede ser nulo.");
        }
        this.creadorCompresor = creadorCompresor;
    }

    public String respaldar(String rutaArchivo) {
        CompresorArchivo compresor = creadorCompresor.crearCompresor();
        String salida = compresor.comprimir(rutaArchivo);
        System.out.println("Respaldo generado: " + salida);
        return salida;
    }
}