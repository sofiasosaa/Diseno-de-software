public class FabricaDronCombate extends FabricaEnemigos {

    private final int multiplicadorDificultad;

    public FabricaDronCombate(int multiplicadorDificultad) {
        this.multiplicadorDificultad = Math.max(1, multiplicadorDificultad);
    }

    @Override
    protected EnemigoAccion crearEnemigo() {
        return new EnemigoAccion(
                "Dron de Combate",
                65 * multiplicadorDificultad,
                22 * multiplicadorDificultad,
                8.2,
                "Patrulla aérea y ataque de flanqueo rápido"
        );
    }
}