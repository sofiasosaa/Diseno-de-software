public abstract class FabricaPersonajes {

    public PersonajeRPG reclutarPersonaje(String nombre) {
        return crearPersonaje(nombre);
    }

    protected abstract PersonajeRPG crearPersonaje(String nombre);
}