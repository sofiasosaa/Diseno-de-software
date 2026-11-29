import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestorCanalesStreaming {

    private final Map<String, List<SeguidorCanal>> seguidoresPorCanal = new HashMap<>();

    public void suscribir(String canalId, SeguidorCanal seguidor) {
        if (canalId == null || canalId.isBlank() || seguidor == null) {
            return;
        }
        String key = canalId.trim();
        List<SeguidorCanal> lista = seguidoresPorCanal.computeIfAbsent(key, k -> new ArrayList<>());
        if (!lista.contains(seguidor)) {
            lista.add(seguidor);
        }
    }

    public void cancelarSuscripcion(String canalId, SeguidorCanal seguidor) {
        if (canalId == null || seguidor == null) {
            return;
        }
        List<SeguidorCanal> lista = seguidoresPorCanal.get(canalId.trim());
        if (lista != null) {
            lista.remove(seguidor);
        }
    }

    public void publicarVideo(String canalId, String titulo, int duracionSegundos) {
        if (canalId == null || canalId.isBlank()) {
            throw new IllegalArgumentException("El identificador del canal es obligatorio.");
        }
        VideoPublicado video = new VideoPublicado(canalId.trim(), titulo, duracionSegundos);
        List<SeguidorCanal> lista = seguidoresPorCanal.get(canalId.trim());
        if (lista != null) {
            for (SeguidorCanal s : new ArrayList<>(lista)) {
                s.alSubirseVideo(video);
            }
        }
    }
}