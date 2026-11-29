public class Main {
    public static void main(String[] args) {
        PantallaPersonal personal = new PantallaPersonal();
        PantallaConsulta consulta = new PantallaConsulta();

        personal.incorporarLibro("LIB-01", "El Quijote", "Miguel de Cervantes", 4);
        consulta.mostrarCatalogo();

        personal.incorporarLibro("LIB-02", "Refactoring", "Martin Fowler", 2);
        personal.modificarEjemplares("LIB-01", 6);

        consulta.mostrarCatalogo();
        consulta.mostrarBusquedaTitulo("Refactoring");
    }
}