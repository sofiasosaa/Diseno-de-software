public class Main {
    public static void main(String[] args) {

        // Módulo 1 obtiene el controlador (aparece "Puerto serial inicializado." una sola vez)
        ControladorHardware modulo1 = ControladorHardware.getInstance();

        // Módulo 2 lo pide desde "otra parte" del sistema
        ControladorHardware modulo2 = ControladorHardware.getInstance();

        System.out.println("¿Misma instancia? " + (modulo1 == modulo2));
        System.out.println("Estado inicial: " + modulo1.leerEstado());

        // Validar disponibilidad y enviar un comando
        System.out.println("¿Disponible? " + modulo1.estaDisponible());
        modulo1.enviarComando("Modulo1", "MOVER_BRAZO_A_POSICION_1");
        System.out.println("Estado: " + modulo2.leerEstado());
        System.out.println("Último comando: " + modulo2.getUltimoComando());

        // Simular que el dispositivo queda ocupado en una operación larga
        modulo1.ocuparDispositivo();
        System.out.println("¿Disponible? " + modulo2.estaDisponible());

        // El módulo 2 intenta enviar un comando mientras está ocupado
        modulo2.enviarComando("Modulo2", "ABRIR_PINZA");

        // Se libera y ahora sí se acepta
        modulo1.liberarDispositivo();
        System.out.println("¿Disponible? " + modulo2.estaDisponible());
        modulo2.enviarComando("Modulo2", "ABRIR_PINZA");
        System.out.println("Estado final: " + modulo1.leerEstado());
    }
}