public class CreadorZIP extends CreadorCompresor {

    @Override
    public CompresorArchivo crearCompresor() {
        return new CompresorZIP();
    }
}