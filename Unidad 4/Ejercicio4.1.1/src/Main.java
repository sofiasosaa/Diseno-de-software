public class Main {
    public static void main(String[] args) {
        EstacionMeteorologica estacion = new EstacionMeteorologica();

        ObservadorTemperatura hall = new PantallaEdificio("Hall Principal");
        ObservadorTemperatura patio = new PantallaEdificio("Patio Central");

        estacion.suscribir(hall);
        estacion.suscribir(patio);

        estacion.setTemperatura(24.5);

        estacion.desuscribir(patio);
        estacion.setTemperatura(27.0);
    }
}