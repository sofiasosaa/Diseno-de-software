public class Main {
    public static void main(String[] args) {
        System.out.println(new FabricaCorreoPostal().cotizarOrden(2.5, 150.0, "San Martín, Mendoza"));
        System.out.println(new FabricaEnvioExpreso().cotizarOrden(1.2, 80.0, "Ciudad de Mendoza"));
        System.out.println(new FabricaRetiroSucursal().cotizarOrden(4.0, 10.0, "Sucursal Centro"));
    }
}