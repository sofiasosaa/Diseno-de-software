import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class EmisorFiscalChile implements EmisorFiscal {

    @Override
    public ComprobanteFiscalElectronico emitirComprobante(ContextoFiscal contexto) {
        validar(contexto);
        String rut = contexto.getCuitOrTaxId();
        String tipoDte = contexto.getCampo("tipoDTE");
        String folio = contexto.getCampo("folio");
        String trackId = "CL-DTE-" + folio;
        String firma = sha256(rut + "|" + tipoDte + "|" + folio + "|" + contexto.getImporteTotal());

        String xml = "<DTE version=\"1.0\">"
                + "<RUTEmisor>" + rut + "</RUTEmisor>"
                + "<TipoDTE>" + tipoDte + "</TipoDTE>"
                + "<Folio>" + folio + "</Folio>"
                + "<MontoTotal>" + contexto.getImporteTotal() + "</MontoTotal>"
                + "<TED>" + firma + "</TED>"
                + "</DTE>";

        return new ComprobanteFiscalElectronico("CL", trackId, firma, xml);
    }

    private void validar(ContextoFiscal contexto) {
        if (contexto == null || contexto.getCuitOrTaxId() == null || contexto.getCuitOrTaxId().isBlank()) {
            throw new IllegalArgumentException("RUT obligatorio para emisión en CL.");
        }
        if (contexto.getImporteTotal() <= 0) {
            throw new IllegalArgumentException("El monto total debe ser mayor a cero.");
        }
        if (contexto.getCampo("tipoDTE") == null || contexto.getCampo("tipoDTE").isBlank()
                || contexto.getCampo("folio") == null || contexto.getCampo("folio").isBlank()) {
            throw new IllegalArgumentException("Faltan campos obligatorios CL: tipoDTE y folio.");
        }
    }

    private String sha256(String entrada) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(entrada.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest).substring(0, 24);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Algoritmo SHA-256 no disponible", e);
        }
    }
}