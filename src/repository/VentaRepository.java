
package repository;

import java.util.ArrayList;
import model.Venta;

public class VentaRepository {

    private ArrayList<Venta> ventas;

    public VentaRepository() {
        this.ventas = new ArrayList<>();
    }

    public boolean guardar(Venta venta) {
        if (venta == null || buscarPorCodigo(venta.getCodigo()) != null) {
            return false;
        }

        ventas.add(venta);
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

    public ArrayList<Venta> listarTodas() {
        return new ArrayList<>(ventas);
    }

    public boolean actualizar(Venta ventaActualizada) {
        if (ventaActualizada == null) {
            return false;
        }

        for (int i = 0; i < ventas.size(); i++) {
            if (ventas.get(i).getCodigo() == ventaActualizada.getCodigo()) {
                ventas.set(i, ventaActualizada);
                return true;
            }
        }

        return false;
    }

    public boolean eliminar(int codigo) {
        Venta venta = buscarPorCodigo(codigo);

        if (venta != null) {
            ventas.remove(venta);
            return true;
        }

        return false;
    }
}

