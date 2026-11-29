public class AtenuadorLucesInteriores implements ActuadorLuzSolar {

    @Override
    public void onNivelLuminosidadCambiado(String idSensor, int lux) {
        int brillo = lux > 800 ? 20 : (lux < 200 ? 100 : 60);
        System.out.println("  [Luces Interiores] Ajustando intensidad al " + brillo + "%");
    }
}