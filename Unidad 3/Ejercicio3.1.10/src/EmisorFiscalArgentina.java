import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class EmisorFiscalArgentina implements EmisorFiscal {

    @Override
    public ComprobanteFiscalElectronico emitirComprobante(ContextoFiscal contexto) {
        validar(contexto);
        String ptoVenta = contexto.getCampo("puntoVenta");
        String tipoCbte = contexto.getCampo("tipoComprobante");
        String cae = "741258963014" + tipoCbte;
        String sello = sha256(contexto.getCuitOrTaxId() + "|" + ptoVenta + "|" + contexto.getImporteTotal() + "|" + cae);

        String xml = "<ComprobanteAR>"
                + "<CUIT>" + contexto.getCuitOrTaxId() + "</CUIT>"
                + "<PtoVenta>" + ptoVenta + "</PtoVenta>"
                + "<Tipo>" + tipoCbte + "</Tipo>"
                + "<Total>" + contexto.getImporteTotal() + "</Total>"
                + "<CAE>" + cae + "</CAE>"
                + "<FirmaDigital>" + sello + "</FirmaDigital>"
                + "</ComprobanteAR>";

        return new ComprobanteFiscalElectronico("AR", cae, sello, xml);
    }

    private void validar(ContextoFiscal contexto) {
        if (contexto == null || contexto.getCuitOrTaxId() == null || contexto.getCuitOrTaxId().isBlank()) {
            throw new IllegalArgumentException("CUIT obligatorio para emisión en AR.");
        }
        if (contexto.getImporteTotal() <= 0) {
            throw new IllegalArgumentException("El importe total debe ser mayor a cero.");
        }
        if (contexto.getCampo("puntoVenta") == null || contexto.getCampo("puntoVenta").isBlank()
                || contexto.getCampo("tipoComprobante") == null || contexto.getCampo("tipoComprobante").isBlank()) {
            throw new IllegalArgumentException("Faltan campos obligatorios AR: puntoVenta y tipoComprobante.");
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