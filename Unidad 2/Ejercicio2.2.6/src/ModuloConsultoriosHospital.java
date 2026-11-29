public class ModuloConsultoriosHospital {

    public void mostrarDatos() {
        ParametrosHospital p = ParametrosHospital.getInstancia();
        System.out.println("[Consultorios] " + p.getNombreHospital()
                + " | " + p.getHoraApertura() + " - " + p.getHoraCierre()
                + " | Turno: " + p.getDuracionTurnoMinutos() + " min");
    }
}
