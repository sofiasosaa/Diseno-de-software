public class CompresorTAR implements CompresorArchivo {

    @Override
    public String comprimir(String archivoOrigen) {
        return archivoOrigen + ".tar";
    }
}