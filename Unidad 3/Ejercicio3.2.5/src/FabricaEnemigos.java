public abstract class FabricaEnemigos {

    public EnemigoAccion generarEnemigo() {
        return crearEnemigo();
    }

    protected abstract EnemigoAccion crearEnemigo();
}