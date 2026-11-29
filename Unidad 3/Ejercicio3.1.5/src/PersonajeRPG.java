public class PersonajeRPG {

    private final String nombre;
    private final String rol;
    private final int vida;
    private final int ataque;
    private final int defensa;
    private final String armaInicial;

    public PersonajeRPG(String nombre, String rol, int vida, int ataque, int defensa, String armaInicial) {
        this.nombre = nombre;
        this.rol = rol;
        this.vida = vida;
        this.ataque = ataque;
        this.defensa = defensa;
        this.armaInicial = armaInicial;
    }

    public void mostrarFicha() {
        System.out.println("[" + rol + "] " + nombre
                + " | HP: " + vida
                + " | ATK: " + ataque
                + " | DEF: " + defensa
                + " | Arma: " + armaInicial);
    }
}
