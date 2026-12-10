package repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.Producto;

/** Almacenamiento en memoria de los productos del menu. */
public class ProductoRepository {

    private final List<Producto> productos;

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

    public List<Producto> listarTodos() {
        return Collections.unmodifiableList(new ArrayList<>(productos));
    }

    public boolean eliminar(int codigo) {
        Producto producto = buscarPorCodigo(codigo);
        if (producto == null) {
            return false;
        }
        productos.remove(producto);
        return true;
    }

    public boolean estaVacio() {
        return productos.isEmpty();
    }
}
