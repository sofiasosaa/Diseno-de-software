public class CreadorAlertaArchivo extends CreadorAlertas {

    private final String archivo;

    public CreadorAlertaArchivo(String archivo) {
        this.archivo = archivo;
    }

    @Override
    protected AlertaServidor crearAlerta() {
        return new AlertaArchivoLog(archivo);
    }
}