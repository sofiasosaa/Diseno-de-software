public class Main {
    public static void main(String[] args) {
        VentanaPrincipal ventana = new VentanaPrincipal("Editor de Notas");
        BotonInteractivo botonGuardar = new BotonInteractivo("Guardar");

        botonGuardar.suscribir(ventana::manejarClicGuardar);
        botonGuardar.suscribir((etiqueta, nro) ->
                System.out.println("[Analytics] Pulsación registrada en '" + etiqueta + "' (" + nro + ")"));

        botonGuardar.simularClic();
        botonGuardar.simularClic();
    }
}