public class FabricaTemaMinimalMovil extends FabricaComponentesUI {

    @Override
    public BotonUI crearBoton(String etiqueta) {
        return new BotonMinimalMovil(etiqueta);
    }

    @Override
    public CampoTextoUI crearCampoTexto(String placeholder) {
        return new CampoMinimalMovil(placeholder);
    }
}