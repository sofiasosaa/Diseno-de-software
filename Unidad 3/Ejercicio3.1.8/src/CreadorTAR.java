public class CreadorTAR extends CreadorCompresor {

    @Override
    public CompresorArchivo crearCompresor() {
        return new CompresorTAR();
    }
}