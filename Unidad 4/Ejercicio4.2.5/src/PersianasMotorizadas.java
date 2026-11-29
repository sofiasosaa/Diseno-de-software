public class PersianasMotorizadas implements ActuadorLuzSolar {

    @Override
    public void onNivelLuminosidadCambiado(String idSensor, int lux) {
        if (lux > 800) {
            System.out.println("  [Persianas] Sol intenso (" + lux + " lux): cerrando persianas al 80%.");
        } else {
            System.out.println("  [Persianas] Luz moderada (" + lux + " lux): abriendo persianas.");
        }
    }
}