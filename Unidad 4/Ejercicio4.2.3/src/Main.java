public class Main {
    public static void main(String[] args) {
        MarcadorJuego marcador = new MarcadorJuego();
        ObservadorPuntuacion pantalla = new PantallaJuegoConsola();
        ObservadorPuntuacion records = new RegistroRecords();

        marcador.suscribir(pantalla);
        marcador.suscribir(records);

        marcador.sumarPuntos(100, "Obstáculo destruido");
        marcador.sumarPuntos(250, "Moneda dorada recolectada");

        marcador.desuscribir(pantalla);
        marcador.sumarPuntos(500, "Bonus de fin de nivel");
    }
}