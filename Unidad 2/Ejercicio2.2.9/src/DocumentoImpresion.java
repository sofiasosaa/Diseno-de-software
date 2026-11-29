public class DocumentoImpresion {

    private final String id;
    private final String nombre;
    private final String sector;
    private final int paginas;

    public DocumentoImpresion(String id, String nombre, String sector, int paginas) {
        if (id == null || id.isBlank() || nombre == null || nombre.isBlank() || sector == null || sector.isBlank()) {
            throw new IllegalArgumentException("Id, nombre y sector son obligatorios.");
        }
        if (paginas <= 0) {
            throw new IllegalArgumentException("La cantidad de páginas debe ser positiva.");
        }
        this.id = id.trim();
        this.nombre = nombre.trim();
        this.sector = sector.trim();
        this.paginas = paginas;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getSector() {
        return sector;
    }

    public int getPaginas() {
        return paginas;
    }

    @Override
    public String toString() {
        return "[" + id + "] '" + nombre + "' (" + sector + ", " + paginas + " págs.)";
    }
}