public class SubsistemasCumplimiento {

    public static ObservadorRiesgoLegal cumplimientoLegal() {
        return new ObservadorRiesgoLegal() {
            @Override
            public String getNombreSubsitema() {
                return "CumplimientoLegal";
            }

            @Override
            public void evaluarCambioRiesgo(CambioPerfilRiesgo cambio) {
                System.out.println("[Cumplimiento Legal] Revisión de KYC para " + cambio.clienteId()
                        + " (" + cambio.nivelAnterior() + " -> " + cambio.nivelNuevo() + ")");
            }
        };
    }

    public static ObservadorRiesgoLegal prevencionLavado() {
        return new ObservadorRiesgoLegal() {
            @Override
            public String getNombreSubsitema() {
                return "PrevencionLavadoActivos";
            }

            @Override
            public void evaluarCambioRiesgo(CambioPerfilRiesgo cambio) {
                if ("ALTO".equalsIgnoreCase(cambio.nivelNuevo())) {
                    throw new IllegalStateException("Timeout al consultar lista restrictiva externa");
                }
                System.out.println("[AML] Monitoreo estándar activo para " + cambio.clienteId());
            }
        };
    }

    public static ObservadorRiesgoLegal reportesRegulatorios() {
        return new ObservadorRiesgoLegal() {
            @Override
            public String getNombreSubsitema() {
                return "ReportesRegulatorios";
            }

            @Override
            public void evaluarCambioRiesgo(CambioPerfilRiesgo cambio) {
                System.out.println("[Reportes Regulatorios] Generando reporte de auditoría para " + cambio.clienteId());
            }
        };
    }
}