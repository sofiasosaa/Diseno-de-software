public class CreadorImportadorJSON extends CreadorImportador {

    @Override
    public ImportadorDatos crearImportador() {
        return new ImportadorJSON();
    }
}