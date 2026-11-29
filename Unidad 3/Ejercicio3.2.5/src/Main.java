public class Main {
    public static void main(String[] args) {
        String tipoSolicitado = "DRON";
        int nivelDificultad = 2;

        FabricaEnemigos fabrica = obtenerFabrica(tipoSolicitado, nivelDificultad);
        fabrica.generarEnemigo().describir();

        new FabricaSoldadoRaso(nivelDificultad).generarEnemigo().describir();
    }

    private static FabricaEnemigos obtenerFabrica(String tipo, int dificultad) {
        return switch (tipo.toUpperCase()) {
            case "SOLDADO" -> new FabricaSoldadoRaso(dificultad);
            case "DRON" -> new FabricaDronCombate(dificultad);
            default -> throw new IllegalArgumentException("Tipo de enemigo inválido: " + tipo);
        };
    }
}