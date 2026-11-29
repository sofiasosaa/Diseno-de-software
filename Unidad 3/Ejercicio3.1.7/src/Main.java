public class Main {
    public static void main(String[] args) {
        FabricaComponentesUI escritorio = new FabricaTemaOscuroEscritorio();
        escritorio.montarPantalla("Guardar", "Buscar archivo...", "reporte_2026");

        System.out.println();

        FabricaComponentesUI movil = new FabricaTemaMinimalMovil();
        movil.montarPantalla("Enviar", "Ingresar código", "9842");
    }
}