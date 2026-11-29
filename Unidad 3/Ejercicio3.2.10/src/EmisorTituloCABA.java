import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class EmisorTituloCABA implements EmisorTituloPropiedad {

    @Override
    public TituloPropiedadElectronico emitirTitulo(ContextoNotarial contexto) {
        validar(contexto);
        String partida = contexto.getRequisito("partidaCatastral");
        String codigoValidacion = "CABA-RPI-" + partida;
        String firma = hash(contexto.getMatriculaInmueble() + "|" + contexto.getTitular() + "|" + partida);

        String doc = "<TituloPropiedadJurisdiccion=\"AR-CABA\">"
                + "<Titular>" + contexto.getTitular() + "</Titular>"
                + "<Documento>" + contexto.getIdentificacionTitular() + "</Documento>"
                + "<Matricula>" + contexto.getMatriculaInmueble() + "</Matricula>"
                + "<PartidaCatastral>" + partida + "</PartidaCatastral>"
                + "<FirmaNotarial>" + firma + "</FirmaNotarial>"
                + "</TituloPropiedad>";

        return new TituloPropiedadElectronico("AR-CABA", codigoValidacion, firma, doc);
    }

    private void validar(ContextoNotarial contexto) {
        if (contexto == null || esVacio(contexto.getTitular())
                || esVacio(contexto.getIdentificacionTitular())
                || esVacio(contexto.getMatriculaInmueble())) {
            throw new IllegalArgumentException("Faltan datos obligatorios de titular o matrícula.");
        }
        if (esVacio(contexto.getRequisito("partidaCatastral"))) {
            throw new IllegalArgumentException("Jurisdicción AR-CABA exige 'partidaCatastral'.");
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