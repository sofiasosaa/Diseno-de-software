public class CreadorGZ extends CreadorCompresor {

    @Override
    public CompresorArchivo crearCompresor() {
        return new CompresorGZ();
    }
}