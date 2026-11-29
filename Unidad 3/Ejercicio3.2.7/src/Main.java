public class Main {
    public static void main(String[] args) {
        FabricaUI vistaEscritorio = new FabricaUIEscritorio();
        vistaEscritorio.renderizarVista("Panel Principal", "Aceptar", "Panel Actualizado");

        System.out.println();

        FabricaUI vistaMovil = new FabricaUIMovil();
        vistaMovil.renderizarVista("Inicio", "Continuar", "Perfil Móvil");
    }
}