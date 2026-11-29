public class Main {
    public static void main(String[] args) {
        SensorFotoelectrico sensorFachada = new SensorFotoelectrico("LUX-SUR-01", 500);
        sensorFachada.suscribir(new PersianasMotorizadas());
        sensorFachada.suscribir(new AtenuadorLucesInteriores());

        sensorFachada.reportarLuminosidad(1200);
        System.out.println();
        sensorFachada.reportarLuminosidad(150);
    }
}