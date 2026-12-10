package view;

import java.util.List;

import exception.NegocioException;
import model.Bebida;
import model.Plato;
import model.Producto;
import service.ProductoService;

/** Interaccion por consola para la gestion de productos del menu. */
public class ProductoView {

    private static final int OPCION_VOLVER = 8;
    private static final int OPCION_PLATO = 1;
    private static final int OPCION_BEBIDA = 2;

    private final ProductoService productoService;
    private final Consola consola;

    public ProductoView(ProductoService productoService, Consola consola) {
        this.productoService = productoService;
        this.consola = consola;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            consola.imprimirTitulo("GESTION DE PRODUCTOS");
            consola.imprimir("1. Ver todos los productos");
            consola.imprimir("2. Ver platos");
            consola.imprimir("3. Ver bebidas");
            consola.imprimir("4. Registrar producto");
            consola.imprimir("5. Actualizar producto");
            consola.imprimir("6. Eliminar producto");
            consola.imprimir("7. Buscar producto por nombre");
            consola.imprimir("8. Volver");

            opcion = consola.leerEnteroEntre("Seleccione una opcion: ", 1, OPCION_VOLVER);

            try {
                switch (opcion) {
                    case 1:
                        mostrarListado("INVENTARIO", productoService.listar());
                        break;
                    case 2:
                        mostrarListado("PLATOS", productoService.listarPorCategoria(Plato.CATEGORIA));
                        break;
                    case 3:
                        mostrarListado("BEBIDAS", productoService.listarPorCategoria(Bebida.CATEGORIA));
                        break;
                    case 4:
                        registrar();
                        break;
                    case 5:
                        actualizar();
                        break;
                    case 6:
                        eliminar();
                        break;
                    case 7:
                        buscar();
                        break;
                    default:
                        break;
                }
            } catch (NegocioException e) {
                consola.imprimir("Error: " + e.getMessage());
            }

        } while (opcion != OPCION_VOLVER);
    }

    private void mostrarListado(String titulo, List<Producto> productos) {
        consola.imprimir("");
        consola.imprimir("===== " + titulo + " =====");

        if (productos.isEmpty()) {
            consola.imprimir("No hay productos para mostrar.");
            return;
        }

        for (Producto producto : productos) {
            consola.imprimir(producto.describir());
        }
    }

    private void registrar() throws NegocioException {
        consola.imprimir("");
        consola.imprimir("===== NUEVO PRODUCTO =====");
        consola.imprimir("1. Plato");
        consola.imprimir("2. Bebida");

        int categoria = consola.leerEnteroEntre("Categoria: ", OPCION_PLATO, OPCION_BEBIDA);

        int codigo = consola.leerEntero("Codigo: ");
        String nombre = consola.leerTextoObligatorio("Nombre: ");
        String descripcion = consola.leerTextoObligatorio("Descripcion: ");
        double precio = consola.leerDecimal("Precio: ");
        int existencia = consola.leerEntero("Existencias: ");

        if (categoria == OPCION_PLATO) {
            boolean esColombiano = consola.leerConfirmacion("Es un plato colombiano");
            productoService.registrarPlato(codigo, nombre, descripcion, precio, existencia, esColombiano);
        } else {
            int mililitros = consola.leerEntero("Contenido en mililitros: ");
            productoService.registrarBebida(codigo, nombre, descripcion, precio, existencia, mililitros);
        }

        consola.imprimir("Producto registrado correctamente.");
    }

    private void actualizar() throws NegocioException {
        consola.imprimir("");
        consola.imprimir("===== ACTUALIZAR PRODUCTO =====");

        int codigo = consola.leerEntero("Codigo del producto: ");
        Producto producto = productoService.buscar(codigo);
        consola.imprimir("Datos actuales: " + producto.describir());

        String nombre = consola.leerTextoObligatorio("Nuevo nombre: ");
        String descripcion = consola.leerTextoObligatorio("Nueva descripcion: ");
        double precio = consola.leerDecimal("Nuevo precio: ");
        int existencia = consola.leerEntero("Nuevas existencias: ");

        productoService.actualizar(codigo, nombre, descripcion, precio, existencia);
        consola.imprimir("Producto actualizado correctamente.");
    }

    private void eliminar() throws NegocioException {
        consola.imprimir("");
        consola.imprimir("===== ELIMINAR PRODUCTO =====");

        int codigo = consola.leerEntero("Codigo del producto: ");
        Producto producto = productoService.buscar(codigo);

        if (!consola.leerConfirmacion("Confirma eliminar " + producto.getNombre())) {
            consola.imprimir("Operacion cancelada.");
            return;
        }

        productoService.eliminar(codigo);
        consola.imprimir("Producto eliminado correctamente.");
    }

    private void buscar() throws NegocioException {
        consola.imprimir("");
        consola.imprimir("===== BUSCAR PRODUCTO =====");

        String texto = consola.leerTextoObligatorio("Texto a buscar: ");
        List<Producto> encontrados = productoService.buscarPorNombre(texto);

        if (encontrados.isEmpty()) {
            consola.imprimir("No se encontraron productos que coincidan con \"" + texto + "\".");
            return;
        }

        for (Producto producto : encontrados) {
            consola.imprimir(producto.describir());
        }
    }
}
