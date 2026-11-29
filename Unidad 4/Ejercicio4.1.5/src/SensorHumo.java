import java.util.ArrayList;
import java.util.List;

public class SensorHumo {

    private final String idSensor;
    private final String ubicacion;
    private final List<ReceptorIncendio> receptores = new ArrayList<>();

    public SensorHumo(String idSensor, String ubicacion) {
        this.idSensor = idSensor;
        this.ubicacion = ubicacion;
    }

    public void suscribir(ReceptorIncendio receptor) {
        if (receptor != null && !receptores.contains(receptor)) {
            receptores.add(receptor);
        }
    }

    public void desuscribir(ReceptorIncendio receptor) {
        receptores.remove(receptor);
    }

    public void dispararAlarmaHumo() {
        System.out.println("⚠ Humo detectado por " + idSensor + " en " + ubicacion);
        for (ReceptorIncendio r : receptores) {
            r.alDetectarHumo(idSensor, ubicacion);
        }
    }
}