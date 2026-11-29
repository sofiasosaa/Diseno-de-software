public class Main {
    public static void main(String[] args) {
        GestorRiesgoBancario gestor = new GestorRiesgoBancario();
        gestor.registrarObservador(SubsistemasCumplimiento.cumplimientoLegal());
        gestor.registrarObservador(SubsistemasCumplimiento.prevencionLavado());
        gestor.registrarObservador(SubsistemasCumplimiento.reportesRegulatorios());

        CambioPerfilRiesgo cambio = new CambioPerfilRiesgo(
                "CLI-7788", "MEDIO", "ALTO", "Incremento inusual de transferencias internacionales");

        ResultadoNotificacionRiesgo resultado = gestor.notificarCambioRiesgo(cambio);
        System.out.println(resultado);
    }
}