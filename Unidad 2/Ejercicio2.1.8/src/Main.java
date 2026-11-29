public class Main {
    public static void main(String[] args) {

        PasarelaPago pasarela = PasarelaPago.getInstance();
        System.out.println("¿Misma instancia? " + (pasarela == PasarelaPago.getInstance()));

        ServicioPedidos pedidos = new ServicioPedidos(pasarela);
        ServicioSuscripciones suscripciones = new ServicioSuscripciones(pasarela);

        pedidos.realizarPedido("Ana", 150.0);
        suscripciones.suscribir("Luis", 20.0);
        pedidos.realizarPedido("Marta", -5.0);
        System.out.println("Transacciones: " + pasarela.getTransacciones());

        PasarelaFalsa falsa = new PasarelaFalsa();
        ServicioPedidos pedidosDePrueba = new ServicioPedidos(falsa);
        pedidosDePrueba.realizarPedido("Test", 999.0);
        System.out.println("Monto registrado por el doble: " + falsa.getUltimoMonto());
    }
}