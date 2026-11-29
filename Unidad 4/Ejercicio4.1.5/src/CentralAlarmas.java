public class CentralAlarmas implements ReceptorIncendio {

    @Override
    public void alDetectarHumo(String idSensor, String ubicacion) {
        System.out.println("[CENTRAL ALARMAS] Sirena activada y aviso a bomberos por " + idSensor + " en " + ubicacion);
    }
}