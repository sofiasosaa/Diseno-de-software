public class Main {
  public static void main(String[] args) {
    CreadorPerfil registroEstudiante = new CreadorPerfilEstudiante();
    registroEstudiante.registrarUsuario("Lucía Fernández");

    CreadorPerfil registroDocente = new CreadorPerfilDocente();
    registroDocente.registrarUsuario("Ing. Martín Gómez");
  }
}