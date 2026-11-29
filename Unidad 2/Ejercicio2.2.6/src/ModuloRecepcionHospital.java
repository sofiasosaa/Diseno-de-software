import java.time.LocalTime;

public class ModuloRecepcionHospital {

    public void actualizarParametros(String nombre, LocalTime apertura, LocalTime cierre, int duracionMin) {
        ParametrosHospital p = ParametrosHospital.getInstancia();
        p.setNombreHospital(nombre);
        p.configurarHorarioAtencion(apertura, cierre);
        p.setDuracionTurnoMinutos(duracionMin);
    }

    public void mostrarDatos() {
        ParametrosHospital p = ParametrosHospital.getInstancia();
        System.out.println("[Recepción] " + p.getNombreHospital()
                + " | " + p.getHoraApertura() + " - " + p.getHoraCierre()
                + " | Turno: " + p.getDuracionTurnoMinutos() + " min");
    }
}