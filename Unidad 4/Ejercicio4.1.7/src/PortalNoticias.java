import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PortalNoticias {

    private final Map<String, List<SuscriptorNoticias>> suscriptoresPorCategoria = new HashMap<>();

    public void suscribir(String categoria, SuscriptorNoticias suscriptor) {
        if (categoria == null || categoria.isBlank() || suscriptor == null) {
            return;
        }
        String key = normalizar(categoria);
        List<SuscriptorNoticias> lista = suscriptoresPorCategoria.computeIfAbsent(key, k -> new ArrayList<>());
        if (!lista.contains(suscriptor)) {
            lista.add(suscriptor);
        }
    }

    public void cancelarSuscripcion(String categoria, SuscriptorNoticias suscriptor) {
        if (categoria == null || suscriptor == null) {
            return;
        }
        List<SuscriptorNoticias> lista = suscriptoresPorCategoria.get(normalizar(categoria));
        if (lista != null) {
            lista.remove(suscriptor);
        }
    }

    public void publicarNoticia(String categoria, String titulo, String resumen) {
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("La categoría es obligatoria.");
        }
        Noticia noticia = new Noticia(categoria.trim(), titulo, resumen);
        List<SuscriptorNoticias> interesados = suscriptoresPorCategoria.get(normalizar(categoria));
        if (interesados != null) {
            for (SuscriptorNoticias s : new ArrayList<>(interesados)) {
                s.recibirNoticia(noticia);
            }
        }
    }

    private String normalizar(String categoria) {
        return categoria.trim().toLowerCase();
    }
}