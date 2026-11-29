

public class Main {
    public static void main(String[] args) {
        FabricaPersonajes fabrica = seleccionarFabrica("ARQUERO");
        PersonajeRPG jugador = fabrica.reclutarPersonaje("Lyra");
        jugador.mostrarFicha();

        new FabricaGuerreros().reclutarPersonaje("Thorin").mostrarFicha();
        new FabricaMagos().reclutarPersonaje("Eldrin").mostrarFicha();
    }

    private static FabricaPersonajes seleccionarFabrica(String tipo) {
        return switch (tipo.toUpperCase()) {
            case "GUERRERO" -> new FabricaGuerreros();
            case "MAGO" -> new FabricaMagos();
            case "ARQUERO" -> new FabricaArqueros();
            default -> throw new IllegalArgumentException("Clase desconocida: " + tipo);
        };
    }
}
