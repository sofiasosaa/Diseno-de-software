public class CreadorImportadorCSV extends CreadorImportador {

    @Override
    public ImportadorDatos crearImportador() {
        return new ImportadorCSV();
    }
}