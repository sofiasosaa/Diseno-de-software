public class CompresorZIP implements CompresorArchivo {

    @Override
    public String comprimir(String archivoOrigen) {
        return archivoOrigen + ".zip";
    }
}