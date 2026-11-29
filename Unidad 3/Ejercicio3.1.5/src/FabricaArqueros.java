public class FabricaArqueros extends FabricaPersonajes {

    @Override
    protected PersonajeRPG crearPersonaje(String nombre) {
        return new PersonajeRPG(nombre, "Arquero", 115, 26, 12, "Arco Largo Compuesto");
    }
}
