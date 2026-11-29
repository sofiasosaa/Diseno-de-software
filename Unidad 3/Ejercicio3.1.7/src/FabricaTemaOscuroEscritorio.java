public class FabricaTemaOscuroEscritorio extends FabricaComponentesUI {

    @Override
    public BotonUI crearBoton(String etiqueta) {
        return new BotonOscuroEscritorio(etiqueta);
    }

    @Override
    public CampoTextoUI crearCampoTexto(String placeholder) {
        return new CampoOscuroEscritorio(placeholder);
    }
}