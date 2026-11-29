public class FabricaUIEscritorio extends FabricaUI {

    @Override
    public BotonMinimal crearBoton(String texto) {
        return new BotonEscritorioMinimal(texto);
    }

    @Override
    public EtiquetaMinimal crearEtiqueta(String texto) {
        return new EtiquetaEscritorioMinimal(texto);
    }
}