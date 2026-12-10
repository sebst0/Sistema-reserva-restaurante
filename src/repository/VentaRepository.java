package repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.Venta;

/** Almacenamiento en memoria de las ventas registradas. */
public class VentaRepository {

    private final List<Venta> ventas;
    private int ultimoCodigo;

    public VentaRepository() {
        this.ventas = new ArrayList<>();
        this.ultimoCodigo = 0;
    }

    /** Codigo correlativo para la siguiente venta. */
    public int siguienteCodigo() {
        return ultimoCodigo + 1;
    }

    public boolean guardar(Venta venta) {
        if (venta == null || buscarPorCodigo(venta.getCodigo()) != null) {
            return false;
        }
        ventas.add(venta);
        ultimoCodigo = Math.max(ultimoCodigo, venta.getCodigo());
        return true;
    }

    public Venta buscarPorCodigo(int codigo) {
        for (Venta venta : ventas) {
            if (venta.getCodigo() == codigo) {
                return venta;
            }
        }
        return null;
    }

    public List<Venta> listarTodas() {
        return Collections.unmodifiableList(new ArrayList<>(ventas));
    }

    public boolean estaVacio() {
        return ventas.isEmpty();
    }
}
