
package repository;

import java.util.ArrayList;
import model.Producto;

public class ProductoRepository {

    private ArrayList<Producto> productos;

    public ProductoRepository() {
        this.productos = new ArrayList<>();
    }

    public boolean guardar(Producto producto) {
        if (producto == null || buscarPorCodigo(producto.getCodigo()) != null) {
            return false;
        }

        productos.add(producto);
        return true;
    }

    public Producto buscarPorCodigo(int codigo) {
        for (Producto producto : productos) {
            if (producto.getCodigo() == codigo) {
                return producto;
            }
        }
        return null;
    }

    public ArrayList<Producto> listarTodos() {
        return new ArrayList<>(productos);
    }

    public boolean actualizar(Producto productoActualizado) {
        if (productoActualizado == null) {
            return false;
        }

        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getCodigo() == productoActualizado.getCodigo()) {
                productos.set(i, productoActualizado);
                return true;
            }
        }

        return false;
    }

    public boolean eliminar(int codigo) {
        Producto producto = buscarPorCodigo(codigo);

        if (producto != null) {
            productos.remove(producto);
            return true;
        }

        return false;
    }
}

