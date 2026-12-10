package repository;

import java.util.ArrayList;
import model.Producto;

public class ProductoRepository {

    private ArrayList<Producto> productos;

    public ProductoRepository() {
        this.productos = new ArrayList<>();
    }

    public void guardar(Producto producto) {
        productos.add(producto);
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
        return productos;
    }

    public boolean eliminar(int codigo) {
        Producto producto = buscarPorCodigo(codigo);

        if (producto != null) {
            productos.remove(producto);
            return true;
        }

        return false;
    }

    public void actualizar(Producto productoActualizado) {
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getCodigo() == productoActualizado.getCodigo()) {
                productos.set(i, productoActualizado);
                return;
            }
        }
    }
}
