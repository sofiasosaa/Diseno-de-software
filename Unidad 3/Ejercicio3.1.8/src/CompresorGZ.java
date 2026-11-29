public class CompresorGZ implements CompresorArchivo {

    @Override
    public String comprimir(String archivoOrigen) {
        return archivoOrigen + ".gz";
    }
}