public record EventoAlerta(TipoAlerta tipo, int severidad, String cuerpo) {

    @Override
    public String toString() {
        return "[" + tipo + " | severidad " + severidad + "] " + cuerpo;
    }
}