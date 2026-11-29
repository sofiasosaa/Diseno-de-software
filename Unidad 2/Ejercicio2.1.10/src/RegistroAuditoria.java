import java.time.Instant;

public record RegistroAuditoria(long secuencia, String idSesion, String operador,
                                String accion, Instant marcaTemporal) {

    @Override
    public String toString() {
        return "#" + secuencia + " | " + marcaTemporal + " | sesion=" + idSesion
                + " | operador=" + operador + " | " + accion;
    }
}