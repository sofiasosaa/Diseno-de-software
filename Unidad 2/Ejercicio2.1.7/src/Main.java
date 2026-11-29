public class Main {
    public static void main(String[] args) throws InterruptedException {

        ColaImpresion cola = ColaImpresion.getInstance();
        System.out.println("¿Misma instancia? " + (cola == ColaImpresion.getInstance()));

        // Tres terminales envían documentos al mismo tiempo (3 hilos)
        Thread terminal1 = new Thread(() -> {
            ColaImpresion.getInstance().encolar("informe.pdf", "Ana");
            ColaImpresion.getInstance().encolar("factura.docx", "Ana");
        });
        Thread terminal2 = new Thread(() -> {
            ColaImpresion.getInstance().encolar("contrato.pdf", "Luis");
            ColaImpresion.getInstance().encolar("foto.png", "Luis");
        });
        Thread terminal3 = new Thread(() -> {
            ColaImpresion.getInstance().encolar("horario.xlsx", "Marta");
            ColaImpresion.getInstance().encolar("carta.docx", "Marta");
        });

        terminal1.start();
        terminal2.start();
        terminal3.start();

        // Esperar a que los tres terminales terminen de enviar
        terminal1.join();
        terminal2.join();
        terminal3.join();

        System.out.println("Pendientes: " + cola.pendientes());

        // La impresora procesa en orden de llegada
        cola.procesarTodos();

        System.out.println("Pendientes: " + cola.pendientes());
        System.out.println("¿Cola vacía? " + cola.estaVacia());
    }
}
