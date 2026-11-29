public class EntidadesRegulatorias {

    public static ObservadorCumplimientoRiesgo prevencionLavadoDinero() {
        return new ObservadorCumplimientoRiesgo() {
            @Override
            public String getNombreEntidad() {
                return "PrevencionLavadoDinero";
            }

            @Override
            public void procesarAlteracionRiesgo(EventoRiesgoCorporativo evento) {
                System.out.println("[PLD] Analizando flujos transfronterizos de cuenta " + evento.cuentaId());
            }
        };
    }

    public static ObservadorCumplimientoRiesgo analisisLegal() {
        return new ObservadorCumplimientoRiesgo() {
            @Override
            public String getNombreEntidad() {
                return "AnalisisLegal";
            }

            @Override
            public void procesarAlteracionRiesgo(EventoRiesgoCorporativo evento) {
                if ("CRITICO".equalsIgnoreCase(evento.nivelNuevo())) {
                    throw new IllegalStateException("Servicio de dictamen legal temporalmente fuera de línea");
                }
                System.out.println("[Legal] Revisión contractual registrada para " + evento.cuentaId());
            }
        };
    }

    public static ObservadorCumplimientoRiesgo organismoReguladorInternacional() {
        return new ObservadorCumplimientoRiesgo() {
            @Override
            public String getNombreEntidad() {
                return "OrganismoReguladorInternacional";
            }

            @Override
            public void procesarAlteracionRiesgo(EventoRiesgoCorporativo evento) {
                System.out.println("[Regulador Internacional] Reporte de alerta emitido para "
                        + evento.cuentaId() + " (" + evento.nivelAnterior() + " -> " + evento.nivelNuevo() + ")");
            }
        };
    }
}