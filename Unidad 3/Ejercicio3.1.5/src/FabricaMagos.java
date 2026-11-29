public class FabricaMagos extends FabricaPersonajes {

    @Override
    protected PersonajeRPG crearPersonaje(String nombre) {
        return new PersonajeRPG(nombre, "Mago", 90, 32, 8, "Báculo Arcano");
    }
}