public class FabricaSoldadoRaso extends FabricaEnemigos {

    private final int multiplicadorDificultad;

    public FabricaSoldadoRaso(int multiplicadorDificultad) {
        this.multiplicadorDificultad = Math.max(1, multiplicadorDificultad);
    }

    @Override
    protected EnemigoAccion crearEnemigo() {
        return new EnemigoAccion(
                "Soldado Raso",
                100 * multiplicadorDificultad,
                15 * multiplicadorDificultad,
                4.5,
                "Avance por cobertura y fuego de supresión"
        );
    }
}