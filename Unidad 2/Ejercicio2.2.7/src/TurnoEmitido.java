public class TurnoEmitido {

    private final int numero;
    private final String terminal;

    public TurnoEmitido(int numero, String terminal) {
        this.numero = numero;
        this.terminal = terminal;
    }

    public int getNumero() {
        return numero;
    }

    public String getTerminal() {
        return terminal;
    }

    @Override
    public String toString() {
        return "N° " + numero + " (Terminal: " + terminal + ")";
    }
}