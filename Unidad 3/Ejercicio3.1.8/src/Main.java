public class Main {
    public static void main(String[] args) {
        ServicioRespaldo respaldoZip = new ServicioRespaldo(new CreadorZIP());
        respaldoZip.respaldar("/var/log/syslog");

        ServicioRespaldo respaldoTar = new ServicioRespaldo(new CreadorTAR());
        respaldoTar.respaldar("/opt/backups/db");

        ServicioRespaldo respaldoGz = new ServicioRespaldo(new CreadorGZ());
        respaldoGz.respaldar("/etc/nginx/nginx.conf");
    }
}