public class EnemigoAccion {

    private final String tipo;
    private final int salud;
    private final int danoAtaque;
    private final double velocidad;
    private final String comportamientoTactico;

    public EnemigoAccion(String tipo, int salud, int danoAtaque, double velocidad, String comportamientoTactico) {
        this.tipo = tipo;
        this.salud = salud;
        this.danoAtaque = danoAtaque;
        this.velocidad = velocidad;
        this.comportamientoTactico = comportamientoTactico;
    }

    public void describir() {
        System.out.println("Enemigo: " + tipo
                + " | Salud: " + salud
                + " | Daño: " + danoAtaque
                + " | Velocidad: " + velocidad
                + " | Táctica: " + comportamientoTactico);
    }
}