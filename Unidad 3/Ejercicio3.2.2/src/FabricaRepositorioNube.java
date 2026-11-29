public class FabricaRepositorioNube extends FabricaRepositorio {

    private final String bucket;
    private final String region;

    public FabricaRepositorioNube(String bucket, String region) {
        this.bucket = bucket;
        this.region = region;
    }

    @Override
    public RepositorioArchivos crearRepositorio() {
        return new RepositorioNube(bucket, region);
    }
}