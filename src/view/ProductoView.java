package view;

import java.util.List;

import exception.NegocioException;
import model.Bebida;
import model.Plato;
import model.Producto;
import service.ProductoService;

/** Interaccion por consola para la gestion de productos del menu. */
public class ProductoView {

    private static final int OPCION_VOLVER = 6;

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
            consola.imprimir("1. Ver productos");
            consola.imprimir("2. Registrar producto");
            consola.imprimir("3. Actualizar producto");
            consola.imprimir("4. Eliminar producto");
            consola.imprimir("5. Buscar producto");
            consola.imprimir("6. Volver");

            opcion = consola.leerEnteroEntre("Seleccione una opcion: ", 1, OPCION_VOLVER);

            try {
                switch (opcion) {
                    case 1:
                        listarProductos();
                        break;
                    case 2:
                        registrar();
                        break;
                    case 3:
                        actualizar();
                        break;
                    case 4:
                        eliminar();
                        break;
                    case 5:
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

    private void listarProductos() {
        consola.imprimir("");
        consola.imprimir("1. Todos los productos");
        consola.imprimir("2. Solo platos");
        consola.imprimir("3. Solo bebidas");

        int filtro = consola.leerEnteroEntre("Seleccione una opcion: ", 1, 3);

        switch (filtro) {
            case 2:
                mostrarListado("PLATOS", productoService.listarPorCategoria(Plato.CATEGORIA));
                break;
            case 3:
                mostrarListado("BEBIDAS", productoService.listarPorCategoria(Bebida.CATEGORIA));
                break;
            default:
                mostrarListado("MENU COMPLETO", productoService.listar());
                break;
        }
    }

    private void registrar() throws NegocioException {
        consola.imprimir("");
        consola.imprimir("Tipo de producto: 1. Plato | 2. Bebida");
        int tipo = consola.leerEnteroEntre("Seleccione el tipo: ", 1, 2);

        int codigo = consola.leerEntero("Codigo: ");
        String nombre = consola.leerTextoObligatorio("Nombre: ");
        String descripcion = consola.leerTextoObligatorio("Descripcion: ");
        double precio = consola.leerDecimal("Precio: ");
        int existencia = consola.leerEntero("Existencias iniciales: ");

        if (tipo == 1) {
            boolean esColombiano = consola.leerConfirmacion("Es plato tipico colombiano?");
            productoService.registrarPlato(codigo, nombre, descripcion, precio, existencia, esColombiano);
        } else {
            int mililitros = consola.leerEntero("Contenido en mililitros (ml): ");
            productoService.registrarBebida(codigo, nombre, descripcion, precio, existencia, mililitros);
        }

        consola.imprimir("Producto registrado correctamente.");
    }

    private void actualizar() throws NegocioException {
        mostrarListado("PRODUCTOS REGISTRADOS", productoService.listar());
        int codigo = consola.leerEntero("Codigo del producto a actualizar: ");

        Producto actual = productoService.buscar(codigo);
        consola.imprimir("Producto actual: " + actual.describir());

        String nombre = consola.leerTextoObligatorio("Nuevo nombre: ");
        String descripcion = consola.leerTextoObligatorio("Nueva descripcion: ");
        double precio = consola.leerDecimal("Nuevo precio: ");
        int existencia = consola.leerEntero("Nuevas existencias: ");

        productoService.actualizar(codigo, nombre, descripcion, precio, existencia);
        consola.imprimir("Producto actualizado correctamente.");
    }

    private void eliminar() throws NegocioException {
        mostrarListado("PRODUCTOS REGISTRADOS", productoService.listar());
        int codigo = consola.leerEntero("Codigo del producto a eliminar: ");

        productoService.eliminar(codigo);
        consola.imprimir("Producto eliminado correctamente.");
    }

    private void buscar() throws NegocioException {
        consola.imprimir("");
        consola.imprimir("1. Buscar por codigo");
        consola.imprimir("2. Buscar por nombre");
        int tipo = consola.leerEnteroEntre("Seleccione una opcion: ", 1, 2);

        if (tipo == 1) {
            int codigo = consola.leerEntero("Codigo a buscar: ");
            Producto producto = productoService.buscar(codigo);
            consola.imprimir(producto.describir());
        } else {
            String texto = consola.leerTextoObligatorio("Nombre o palabra clave: ");
            List<Producto> encontrados = productoService.buscarPorNombre(texto);
            if (encontrados.isEmpty()) {
                consola.imprimir("No se encontraron productos que coincidan con \"" + texto + "\".");
            } else {
                mostrarListado("RESULTADOS DE BUSQUEDA", encontrados);
            }
        }
    }

    private void mostrarListado(String titulo, List<Producto> productos) {
        consola.imprimir("");
        consola.imprimir("===== " + titulo + " =====");

        if (productos.isEmpty()) {
            consola.imprimir("No hay productos registrados.");
            return;
        }

        for (Producto producto : productos) {
            consola.imprimir(producto.describir());
        }
    }
}