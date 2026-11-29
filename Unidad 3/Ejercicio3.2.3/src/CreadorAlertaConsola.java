public class CreadorAlertaConsola extends CreadorAlertas {

    @Override
    protected AlertaServidor crearAlerta() {
        return new AlertaConsola();
    }
}