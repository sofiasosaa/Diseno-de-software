public abstract class FabricaComponentesUI {

    public abstract BotonUI crearBoton(String etiqueta);

    public abstract CampoTextoUI crearCampoTexto(String placeholder);

    public void montarPantalla(String textoBoton, String placeholderCampo, String valorPrueba) {
        BotonUI boton = crearBoton(textoBoton);
        CampoTextoUI campo = crearCampoTexto(placeholderCampo);
        System.out.println(boton.renderizar());
        System.out.println(campo.renderizar());
        campo.alEscribir(valorPrueba);
        boton.alPulsar();
    }
}