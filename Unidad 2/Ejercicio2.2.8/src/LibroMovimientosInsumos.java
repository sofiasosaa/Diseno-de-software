import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibroMovimientosInsumos {

    private static LibroMovimientosInsumos instancia;
    private final List<MovimientoInsumo> movimientos;

    private LibroMovimientosInsumos() {
        this.movimientos = new ArrayList<>();
    }

    public static LibroMovimientosInsumos getInstancia() {
        if (instancia == null) {
            instancia = new LibroMovimientosInsumos();
        }
        return instancia;
    }

    public void registrarEntrada(String codigoInsumo, int cantidad, String sector, LocalDate fecha) {
        movimientos.add(new MovimientoInsumo(codigoInsumo, TipoMovimientoInsumo.ENTRADA, cantidad, sector, fecha));
    }

    public void registrarSalida(String codigoInsumo, int cantidad, String sector, LocalDate fecha) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad de salida debe ser positiva.");
        }
        int saldoActual = calcularSaldo(codigoInsumo);
        if (cantidad > saldoActual) {
            throw new IllegalStateException("Saldo insuficiente para " + codigoInsumo
                    + " (disponible: " + saldoActual + ", solicitado: " + cantidad + ")");
        }
        movimientos.add(new MovimientoInsumo(codigoInsumo, TipoMovimientoInsumo.SALIDA, cantidad, sector, fecha));
    }

    public int calcularSaldo(String codigoInsumo) {
        if (codigoInsumo == null || codigoInsumo.isBlank()) {
            return 0;
        }
        String buscado = codigoInsumo.trim();
        int saldo = 0;
        for (MovimientoInsumo m : movimientos) {
            if (m.getCodigoInsumo().equals(buscado)) {
                if (m.getTipo() == TipoMovimientoInsumo.ENTRADA) {
                    saldo += m.getCantidad();
                } else {
                    saldo -= m.getCantidad();
                }
            }
        }
        return saldo;
    }

    public List<MovimientoInsumo> obtenerHistorial() {
        return Collections.unmodifiableList(movimientos);
    }

    public List<MovimientoInsumo> filtrarPorInsumo(String codigoInsumo) {
        String buscado = codigoInsumo == null ? "" : codigoInsumo.trim();
        List<MovimientoInsumo> res = new ArrayList<>();
        for (MovimientoInsumo m : movimientos) {
            if (m.getCodigoInsumo().equals(buscado)) {
                res.add(m);
            }
        }
        return Collections.unmodifiableList(res);
    }

    public List<MovimientoInsumo> filtrarPorSector(String sector) {
        String buscado = sector == null ? "" : sector.trim().toLowerCase();
        List<MovimientoInsumo> res = new ArrayList<>();
        for (MovimientoInsumo m : movimientos) {
            if (m.getSector().toLowerCase().equals(buscado)) {
                res.add(m);
            }
        }
        return Collections.unmodifiableList(res);
    }
}