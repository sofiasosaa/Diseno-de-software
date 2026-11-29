public class Main {
    public static void main(String[] args) {
        new ProcesadorImportacion(new CreadorImportadorCSV()).ejecutarImportacion("101, Ana, Activo");
        new ProcesadorImportacion(new CreadorImportadorXML()).ejecutarImportacion("<item><nombre>SensorA</nombre></item>");
        new ProcesadorImportacion(new CreadorImportadorJSON()).ejecutarImportacion("{\"id\": 5, \"estado\": \"ok\"}");
    }
}