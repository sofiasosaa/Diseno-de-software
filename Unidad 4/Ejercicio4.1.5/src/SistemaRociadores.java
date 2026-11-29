public class SistemaRociadores implements ReceptorIncendio {

    @Override
    public void alDetectarHumo(String idSensor, String ubicacion) {
        System.out.println("[ROCIADORES] Abriendo válvulas de aspersión en zona: " + ubicacion);
    }
}