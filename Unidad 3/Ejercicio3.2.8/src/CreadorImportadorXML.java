public class CreadorImportadorXML extends CreadorImportador {

    @Override
    public ImportadorDatos crearImportador() {
        return new ImportadorXML();
    }
}