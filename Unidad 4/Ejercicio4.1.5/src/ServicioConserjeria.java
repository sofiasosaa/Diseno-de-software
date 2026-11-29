public class ServicioConserjeria implements ReceptorIncendio {

    @Override
    public void alDetectarHumo(String idSensor, String ubicacion) {
        System.out.println("[CONSERJERÍA] Desbloqueando puertas de evacuación cerca de " + ubicacion);
    }
}