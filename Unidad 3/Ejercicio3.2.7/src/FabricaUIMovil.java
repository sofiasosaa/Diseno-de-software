public class FabricaUIMovil extends FabricaUI {

    @Override
    public BotonMinimal crearBoton(String texto) {
        return new BotonMovilMinimal(texto);
    }

    @Override
    public EtiquetaMinimal crearEtiqueta(String texto) {
        return new EtiquetaMovilMinimal(texto);
    }
}