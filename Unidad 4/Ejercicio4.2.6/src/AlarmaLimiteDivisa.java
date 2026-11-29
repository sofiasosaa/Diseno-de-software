public class AlarmaLimiteDivisa implements ObservadorDivisa {

    private final double limiteSuperior;

    public AlarmaLimiteDivisa(double limiteSuperior) {
        this.limiteSuperior = limiteSuperior;
    }

    @Override
    public void onActualizacionDivisa(CotizacionDivisa c) {
        if (c.valorActual() >= limiteSuperior) {
            System.out.printf("[ALARMA LÍMITE] %s alcanzó %.2f (límite %.2f)%n",
                    c.divisa(), c.valorActual(), limiteSuperior);
        }
    }
}