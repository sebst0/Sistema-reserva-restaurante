package service;

import exception.NegocioException;
import java.util.ArrayList;
import java.util.List;
import model.Bebida;
import model.Plato;
import model.Producto;
import repository.ProductoRepository;

/**
 * Reglas de negocio de los productos del menu: registro, consulta,
 * actualizacion y eliminacion, con todas las validaciones asociadas.
 */
public class ProductoService {

    private static final int CODIGO_MINIMO = 1;

    private static final double PRECIO_LIMITE_INFERIOR = 0.0;
    private static final int EXISTENCIA_MINIMA = 0;
    private static final int MILILITROS_MINIMOS = 1;

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public Producto registrarPlato(int codigo, String nombre, String descripcion,
                                   double precio, int existencia, boolean esColombiano)
                                   throws NegocioException {

        validarProducto(codigo, nombre, descripcion, precio, existencia);
        Producto producto = new Plato(codigo, nombre.trim(), descripcion.trim(),
                                      precio, existencia, esColombiano);

        if (!repository.guardar(producto)) {
            throw new NegocioException("Ya existe un producto con el codigo " + codigo + ".");
        }
        return producto;
    }

    public Producto registrarBebida(int codigo, String nombre, String descripcion,
                                    double precio, int existencia, int mililitros)
                                    throws NegocioException {

        validarProducto(codigo, nombre, descripcion, precio, existencia);

        if (mililitros < MILILITROS_MINIMOS) {
            throw new NegocioException("El contenido de la bebida debe ser mayor que cero.");
        }

        Producto producto = new Bebida(codigo, nombre.trim(), descripcion.trim(),
                                       precio, existencia, mililitros);

        if (!repository.guardar(producto)) {
            throw new NegocioException("Ya existe un producto con el codigo " + codigo + ".");
        }
        return producto;
    }

    public void actualizar(int codigo, String nombre, String descripcion,
                           double precio, int existencia) throws NegocioException {

        Producto producto = buscar(codigo);
        validarProducto(codigo, nombre, descripcion, precio, existencia);

        producto.setNombre(nombre.trim());
        producto.setDescripcion(descripcion.trim());
        producto.setPrecio(precio);
        producto.setExistencia(existencia);
    }

    public void eliminar(int codigo) throws NegocioException {
        if (!repository.eliminar(codigo)) {
            throw new NegocioException("No existe un producto con el codigo " + codigo + ".");
        }
    }

    public Producto buscar(int codigo) throws NegocioException {
        Producto producto = repository.buscarPorCodigo(codigo);
        if (producto == null) {
            throw new NegocioException("No existe un producto con el codigo " + codigo + ".");
        }
        return producto;
    }

    public List<Producto> listar() {
        return repository.listarTodos();
    }

    public List<Producto> listarPorCategoria(String categoria) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto producto : repository.listarTodos()) {
            if (producto.getCategoria().equalsIgnoreCase(categoria)) {
                resultado.add(producto);
            }
        }
        return resultado;
    }

    public List<Producto> buscarPorNombre(String texto) throws NegocioException {
        if (texto == null || texto.trim().isEmpty()) {
            throw new NegocioException("Debe indicar un texto para buscar.");
        }

        String patron = texto.trim().toLowerCase();
        List<Producto> resultado = new ArrayList<>();

        for (Producto producto : repository.listarTodos()) {
            if (producto.getNombre().toLowerCase().contains(patron)) {
                resultado.add(producto);
            }
        }
        return resultado;
    }

    private void validarProducto(int codigo, String nombre, String descripcion,
                                 double precio, int existencia) throws NegocioException {

        if (codigo < CODIGO_MINIMO) {
            throw new NegocioException("El codigo del producto debe ser mayor que cero.");
        }
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new NegocioException("El nombre del producto no puede estar vacio.");
        }
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new NegocioException("La descripcion del producto no puede estar vacia.");
        }
        if (precio <= PRECIO_LIMITE_INFERIOR) {
            throw new NegocioException("El precio del producto debe ser mayor que cero.");
        }
        if (existencia < EXISTENCIA_MINIMA) {
            throw new NegocioException("Las existencias no pueden ser negativas.");
        }
    }
}