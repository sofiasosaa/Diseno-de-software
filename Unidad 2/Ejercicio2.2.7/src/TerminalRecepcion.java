public class TerminalRecepcion {

    private final String codigoTerminal;
    private final EmisorTurnos emisor = EmisorTurnos.getInstancia();

    public TerminalRecepcion(String codigoTerminal) {
        this.codigoTerminal = codigoTerminal;
    }

    public int solicitarNumero() {
        return emisor.emitirSiguiente(codigoTerminal);
    }
}