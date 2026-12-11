
package view;

import exception.NegocioException;
import java.util.List;
import model.EstadoPedido;
import model.Pedido;
import model.Producto;
import service.MesaService;
import service.PedidoService;
import service.ProductoService;

/** Interaccion por consola para la gestion de pedidos. */
public class PedidoView {

    private static final int OPCION_VOLVER = 5;
    private static final int CODIGO_FIN = 0;
    private static final int ESTADO_MINIMO = 1;
    private static final int ESTADO_MAXIMO = 4;

    private final PedidoService pedidoService;
    private final ProductoService productoService;
    private final MesaService mesaService;
    private final Consola consola;

    public PedidoView(PedidoService pedidoService,
                      ProductoService productoService,
                      MesaService mesaService,
                      Consola consola) {

        this.pedidoService = pedidoService;
        this.productoService = productoService;
        this.mesaService = mesaService;
        this.consola = consola;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            consola.imprimirTitulo("GESTION DE PEDIDOS");
            consola.imprimir("1. Registrar pedido");
            consola.imprimir("2. Consultar pedidos");
            consola.imprimir("3. Actualizar estado de pedido");
            consola.imprimir("4. Cancelar pedido");
            consola.imprimir("5. Volver");

            opcion = consola.leerEnteroEntre("Seleccione una opcion: ", 1, OPCION_VOLVER);

            try {
                switch (opcion) {
                    case 1:
                        registrarPedido();
                        break;
                    case 2:
                        mostrarPedidos();
                        break;
                    case 3:
                        actualizarEstado();
                        break;
                    case 4:
                        cancelarPedido();
                        break;
                    default:
                        break;
                }
            } catch (NegocioException e) {
                consola.imprimir("Error: " + e.getMessage());
            }

        } while (opcion != OPCION_VOLVER);
    }

    public void mostrarPedidos() throws NegocioException {
        List<Pedido> pedidos = pedidoService.listar();

        if (pedidos.isEmpty()) {
            throw new NegocioException("No existen pedidos registrados.");
        }

        for (Pedido pedido : pedidos) {
            consola.imprimir(pedido.describir());
        }
    }

    private void registrarPedido() throws NegocioException {
        mostrarMesas();
        int numeroMesa = consola.leerEntero("Numero de mesa: ");
        Pedido pedido = pedidoService.iniciarPedido(numeroMesa);

        consola.imprimir("");
        consola.imprimir("Ingrese los productos del pedido. Use 0 para terminar.");

        boolean continuar = true;
        while (continuar) {
            mostrarProductos();
            int codigoProducto = consola.leerEntero("Codigo del producto (0 para terminar): ");

            if (codigoProducto == CODIGO_FIN) {
                continuar = false;
            } else {
                int cantidad = consola.leerEntero("Cantidad: ");
                try {
                    pedidoService.agregarProducto(pedido, codigoProducto, cantidad);
                    consola.imprimir("Producto agregado al pedido.");
                } catch (NegocioException e) {
                    consola.imprimir("Error: " + e.getMessage());
                }
            }
        }

        if (pedido.isVacio()) {
            throw new NegocioException("No se registro ningun producto. El pedido fue descartado.");
        }

        pedidoService.confirmarPedido(pedido);
        consola.imprimir("Pedido registrado correctamente.");
        consola.imprimir(pedido.describir());
    }

    private void actualizarEstado() throws NegocioException {
        mostrarPedidos();

        int codigo = consola.leerEntero("Codigo del pedido: ");
        consola.imprimir("1. Pendiente");
        consola.imprimir("2. En preparacion");
        consola.imprimir("3. Listo");
        consola.imprimir("4. Entregado");

        int opcion = consola.leerEnteroEntre("Nuevo estado: ", ESTADO_MINIMO, ESTADO_MAXIMO);
        EstadoPedido nuevoEstado = mapEstado(opcion);

        pedidoService.cambiarEstado(codigo, nuevoEstado);
        consola.imprimir("Estado actualizado a " + nuevoEstado.getEtiqueta() + ".");

        if (nuevoEstado == EstadoPedido.ENTREGADO) {
            consola.imprimir("La mesa quedo disponible y la venta fue registrada.");
        }
    }

    private void cancelarPedido() throws NegocioException {
        mostrarPedidos();

        int codigo = consola.leerEntero("Codigo del pedido a cancelar: ");
        pedidoService.cancelar(codigo);

        consola.imprimir("Pedido cancelado. Se restauro el inventario y se libero la mesa.");
    }

    private EstadoPedido mapEstado(int opcion) {
        switch (opcion) {
            case 1:
                return EstadoPedido.PENDIENTE;
            case 2:
                return EstadoPedido.EN_PREPARACION;
            case 3:
                return EstadoPedido.LISTO;
            default:
                return EstadoPedido.ENTREGADO;
        }
    }

    private void mostrarMesas() {
        consola.imprimir("");
        consola.imprimir("===== MESAS =====");
        mesaService.listar().forEach(mesa -> consola.imprimir(mesa.describir()));
    }

    private void mostrarProductos() {
        consola.imprimir("");
        consola.imprimir("===== PRODUCTOS DISPONIBLES =====");
        for (Producto producto : productoService.listar()) {
            consola.imprimir(producto.describir());
        }
    }
}
 