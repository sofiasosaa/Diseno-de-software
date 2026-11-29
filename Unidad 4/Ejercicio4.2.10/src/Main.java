public class Main {
    public static void main(String[] args) {
        MonitorCumplimientoCorporativo monitor = new MonitorCumplimientoCorporativo();
        monitor.registrarEntidad(EntidadesRegulatorias.prevencionLavadoDinero());
        monitor.registrarEntidad(EntidadesRegulatorias.analisisLegal());
        monitor.registrarEntidad(EntidadesRegulatorias.organismoReguladorInternacional());

        EventoRiesgoCorporativo evento = new EventoRiesgoCorporativo(
                "CTA-CORP-409", "MODERADO", "CRITICO", "Operación atípica en jurisdicción offshore");

        InformeAuditoriaRiesgo informe = monitor.notificarAlteracion(evento);
        System.out.println(informe);
    }
}