public abstract class CreadorAlertas {

    protected abstract AlertaServidor crearAlerta();

    public void notificarIncidente(String mensaje) {
        AlertaServidor alerta = crearAlerta();
        alerta.emitir(mensaje);
    }
}