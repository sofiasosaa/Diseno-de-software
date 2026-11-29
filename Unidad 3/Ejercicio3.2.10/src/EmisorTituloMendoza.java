import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class EmisorTituloMendoza implements EmisorTituloPropiedad {

    @Override
    public TituloPropiedadElectronico emitirTitulo(ContextoNotarial contexto) {
        validar(contexto);
        String escribano = contexto.getRequisito("registroEscribano");
        String folioReal = contexto.getRequisito("folioReal");
        String codigoValidacion = "MDZ-REG-" + folioReal;
        String firma = hash(contexto.getMatriculaInmueble() + "|" + contexto.getIdentificacionTitular() + "|" + escribano);

        String doc = "<TituloPropiedadJurisdiccion=\"AR-MZA\">"
                + "<Titular>" + contexto.getTitular() + "</Titular>"
                + "<DNI_CUIT>" + contexto.getIdentificacionTitular() + "</DNI_CUIT>"
                + "<Matricula>" + contexto.getMatriculaInmueble() + "</Matricula>"
                + "<FolioReal>" + folioReal + "</FolioReal>"
                + "<Escribano>" + escribano + "</Escribano>"
                + "<FirmaNotarial>" + firma + "</FirmaNotarial>"
                + "</TituloPropiedad>";

        return new TituloPropiedadElectronico("AR-MZA", codigoValidacion, firma, doc);
    }

    private void validar(ContextoNotarial contexto) {
        if (contexto == null || esVacio(contexto.getTitular())
                || esVacio(contexto.getIdentificacionTitular())
                || esVacio(contexto.getMatriculaInmueble())) {
            throw new IllegalArgumentException("Faltan datos obligatorios de titular o matrícula.");
        }
        if (esVacio(contexto.getRequisito("registroEscribano")) || esVacio(contexto.getRequisito("folioReal"))) {
            throw new IllegalArgumentException("Jurisdicción AR-MZA exige 'registroEscribano' y 'folioReal'.");
        }
    }

    private boolean esVacio(String valor) {
        return valor == null || valor.isBlank();
    }

    private String hash(String entrada) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(entrada.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest).substring(0, 24);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Error generando firma digital", e);
        }
    }
}