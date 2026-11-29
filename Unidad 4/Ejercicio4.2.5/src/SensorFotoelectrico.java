import java.util.ArrayList;
import java.util.List;

public class SensorFotoelectrico {

    private final String idSensor;
    private final List<ActuadorLuzSolar> actuadores = new ArrayList<>();
    private int luxActual;

    public SensorFotoelectrico(String idSensor, int luxInicial) {
        this.idSensor = idSensor;
        this.luxActual = luxInicial;
    }

    public void suscribir(ActuadorLuzSolar actuador) {
        if (actuador != null && !actuadores.contains(actuador)) {
            actuadores.add(actuador);
        }
    }

    public void desuscribir(ActuadorLuzSolar actuador) {
        actuadores.remove(actuador);
    }

    public void reportarLuminosidad(int nuevoLux) {
        if (nuevoLux < 0) {
            throw new IllegalArgumentException("La luminosidad en lux no puede ser negativa.");
        }
        this.luxActual = nuevoLux;
        System.out.println("[" + idSensor + "] Luminosidad reportada: " + luxActual + " lux");
        for (ActuadorLuzSolar act : new ArrayList<>(actuadores)) {
            act.onNivelLuminosidadCambiado(idSensor, luxActual);
        }
    }
}