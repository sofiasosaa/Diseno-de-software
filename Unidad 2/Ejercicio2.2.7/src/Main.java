public class Main {
    public static void main(String[] args) {
        TerminalRecepcion t1 = new TerminalRecepcion("T-1");
        TerminalRecepcion t2 = new TerminalRecepcion("T-2");
        TerminalRecepcion t3 = new TerminalRecepcion("T-3");

        TerminalRecepcion[] terminales = {t1, t2, t3};

        for (int i = 0; i < 24; i++) {
            TerminalRecepcion actual = terminales[i % terminales.length];
            int nro = actual.solicitarNumero();
            System.out.println("Entregado " + nro);
        }

        EmisorTurnos emisor = EmisorTurnos.getInstancia();
        System.out.println("Último número emitido (sin incrementar): " + emisor.getUltimoNumeroEmitido());
        System.out.println("Total emitidos: " + emisor.getHistorial().size());
    }
}
