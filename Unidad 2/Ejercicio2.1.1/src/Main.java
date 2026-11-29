public class Main {
    public static void main(String[] args) {
        ConfiguracionAplicacion config1 = ConfiguracionAplicacion.getInstancia();
        ConfiguracionAplicacion config2 = ConfiguracionAplicacion.getInstancia();

        System.out.println("Misma instancia: " + (config1 == config2));
        System.out.println("Nombre de app: " + config1.obtenerValor("app.nombre"));
        System.out.println("Entorno: " + config2.obtenerValor("app.entorno"));
        System.out.println("Puerto: " + config1.obtenerValorO("app.puerto", "8080"));
    }
}