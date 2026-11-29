public class PantallaEdificio implements ObservadorTemperatura {

    private final String ubicacion;

    public PantallaEdificio(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    @Override
    public void actualizarTemperatura(double nuevaTemperatura) {
        System.out.println("[Pantalla " + ubicacion + "] Temperatura actual: " + nuevaTemperatura + " °C");
    }
}