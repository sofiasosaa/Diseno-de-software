public final class TituloPropiedadElectronico {

    private final String jurisdiccion;
    private final String codigoValidacionNotarial;
    private final String firmaDigital;
    private final String documentoOficial;

    public TituloPropiedadElectronico(String jurisdiccion, String codigoValidacionNotarial,
                                      String firmaDigital, String documentoOficial) {
        this.jurisdiccion = jurisdiccion;
        this.codigoValidacionNotarial = codigoValidacionNotarial;
        this.firmaDigital = firmaDigital;
        this.documentoOficial = documentoOficial;
    }

    public String getJurisdiccion() {
        return jurisdiccion;
    }

    public String getCodigoValidacionNotarial() {
        return codigoValidacionNotarial;
    }

    public String getFirmaDigital() {
        return firmaDigital;
    }

    public String getDocumentoOficial() {
        return documentoOficial;
    }

    @Override
    public String toString() {
        return "[" + jurisdiccion + "] Código Notarial: " + codigoValidacionNotarial
                + " | Firma: " + firmaDigital + "\n" + documentoOficial;
    }
}