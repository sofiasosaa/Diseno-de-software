public class FabricaGuerreros extends FabricaPersonajes {

    @Override
    protected PersonajeRPG crearPersonaje(String nombre) {
        return new PersonajeRPG(nombre, "Guerrero", 150, 22, 18, "Espada Bastarda");
    }
}
