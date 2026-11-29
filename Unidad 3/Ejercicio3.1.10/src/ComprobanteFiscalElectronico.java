public final class ComprobanteFiscalElectronico {

    private final String jurisdiccion;
    private final String codigoAutorizacion;
    private final String selloDigital;
    private final String xmlFirmado;

    public ComprobanteFiscalElectronico(String jurisdiccion, String codigoAutorizacion,
                                        String selloDigital, String xmlFirmado) {
        this.jurisdiccion = jurisdiccion;
        this.codigoAutorizacion = codigoAutorizacion;
        this.selloDigital = selloDigital;
        this.xmlFirmado = xmlFirmado;
    }

    public String getJurisdiccion() {
        return jurisdiccion;
    }

    public String getCodigoAutorizacion() {
        return codigoAutorizacion;
    }

    public String getSelloDigital() {
        return selloDigital;
    }

    public String getXmlFirmado() {
        return xmlFirmado;
    }

    @Override
    public String toString() {
        return "[" + jurisdiccion + "] CAE/Auth: " + codigoAutorizacion
                + " | Firma: " + selloDigital + "\n" + xmlFirmado;
    }
}