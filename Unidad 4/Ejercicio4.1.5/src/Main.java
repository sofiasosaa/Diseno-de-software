public class Main {
    public static void main(String[] args) {
        ReceptorIncendio alarmas = new CentralAlarmas();
        ReceptorIncendio rociadores = new SistemaRociadores();
        ReceptorIncendio conserjeria = new ServicioConserjeria();

        SensorHumo sensorPiso2 = new SensorHumo("HUM-P2-01", "Piso 2 - Ala Norte");
        sensorPiso2.suscribir(alarmas);
        sensorPiso2.suscribir(rociadores);
        sensorPiso2.suscribir(conserjeria);

        SensorHumo sensorSubsuelo = new SensorHumo("HUM-SS-02", "Subsuelo - Estacionamiento");
        sensorSubsuelo.suscribir(alarmas);
        sensorSubsuelo.suscribir(conserjeria);

        sensorPiso2.dispararAlarmaHumo();
        System.out.println();
        sensorSubsuelo.dispararAlarmaHumo();
    }
}