public abstract class FabricaUI {

    public abstract BotonMinimal crearBoton(String texto);

    public abstract EtiquetaMinimal crearEtiqueta(String texto);

    public void renderizarVista(String tituloEtiqueta, String textoBoton, String nuevoValor) {
        EtiquetaMinimal etiqueta = crearEtiqueta(tituloEtiqueta);
        BotonMinimal boton = crearBoton(textoBoton);
        System.out.println(etiqueta.dibujar());
        System.out.println(boton.dibujar());
        etiqueta.actualizarTexto(nuevoValor);
        boton.pulsar();
    }
}