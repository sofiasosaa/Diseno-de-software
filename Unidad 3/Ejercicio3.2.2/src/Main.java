public class Main {
    public static void main(String[] args) {
        String preferencia = "NUBE"; // Probar con "LOCAL"

        FabricaRepositorio fabrica = obtenerFabricaSegunPreferencia(preferencia);
        GestorMultimedia gestor = new GestorMultimedia(fabrica);
        gestor.procesarArchivo("presentacion.mp4", "Datos de video de prueba");
    }

    private static FabricaRepositorio obtenerFabricaSegunPreferencia(String preferencia) {
        return switch (preferencia.toUpperCase()) {
            case "LOCAL" -> new FabricaRepositorioLocal("C:/MediaApp/Archivos");
            case "NUBE" -> new FabricaRepositorioNube("media-app-prod", "sa-east-1");
            default -> throw new IllegalArgumentException("Preferencia desconocida: " + preferencia);
        };
    }
}