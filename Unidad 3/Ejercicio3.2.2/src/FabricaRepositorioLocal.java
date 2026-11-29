public class FabricaRepositorioLocal extends FabricaRepositorio {

    private final String rutaCarpeta;

    public FabricaRepositorioLocal(String rutaCarpeta) {
        this.rutaCarpeta = rutaCarpeta;
    }

    @Override
    public RepositorioArchivos crearRepositorio() {
        return new RepositorioDiscoLocal(rutaCarpeta);
    }
}