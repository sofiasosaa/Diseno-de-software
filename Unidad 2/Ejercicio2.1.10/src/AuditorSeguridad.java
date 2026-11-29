import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public final class AuditorSeguridad {

    private static final AuditorSeguridad INSTANCIA = new AuditorSeguridad();

    private final List<RegistroAuditoria> traza = new ArrayList<>();
    private final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();

    private AuditorSeguridad() {
        if (INSTANCIA != null) {
            throw new IllegalStateException("Ya existe una instancia de AuditorSeguridad");
        }
        System.out.println("Auditor de seguridad inicializado.");
    }

    public static AuditorSeguridad getInstance() {
        return INSTANCIA;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Singleton no clonable");
    }

    public RegistroAuditoria registrar(String idSesion, String operador, String accion) {
        lock.writeLock().lock();
        try {
            long secuencia = traza.size() + 1;
            Instant ahora = Instant.now();
            if (!traza.isEmpty()) {
                Instant ultima = traza.get(traza.size() - 1).marcaTemporal();
                if (ahora.isBefore(ultima)) {
                    ahora = ultima;
                }
            }
            RegistroAuditoria reg = new RegistroAuditoria(secuencia, idSesion, operador, accion, ahora);
            traza.add(reg);
            return reg;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public int totalRegistros() {
        lock.readLock().lock();
        try {
            return traza.size();
        } finally {
            lock.readLock().unlock();
        }
    }

    public List<RegistroAuditoria> consultarTraza() {
        lock.readLock().lock();
        try {
            return Collections.unmodifiableList(new ArrayList<>(traza));
        } finally {
            lock.readLock().unlock();
        }
    }

    public boolean verificarOrden() {
        lock.readLock().lock();
        try {
            for (int i = 0; i < traza.size(); i++) {
                if (traza.get(i).secuencia() != i + 1) {
                    return false;
                }
                if (i > 0 && traza.get(i).marcaTemporal().isBefore(traza.get(i - 1).marcaTemporal())) {
                    return false;
                }
            }
            return true;
        } finally {
            lock.readLock().unlock();
        }
    }
}
