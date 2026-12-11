
package pruebas;

import exception.NegocioException;
import model.EstadoPedido;
import model.Pedido;
import repository.MesaRepository;
import repository.PedidoRepository;
import repository.ProductoRepository;
import repository.VentaRepository;
import service.MesaService;
import service.PedidoService;
import service.ProductoService;
import service.VentaService;

/**
 * Pruebas automatizadas de la capa de servicio.
 */
public class PruebasServicios {

    private static final String CLIENTE = "Ana";

    @FunctionalInterface
    private interface Prueba {
        void ejecutar() throws Exception;
    }

    @FunctionalInterface
    private interface Accion {
        void ejecutar() throws NegocioException;
    }

    private static int ejecutadas = 0;
    private static int fallidas = 0;

    public static void main(String[] args) {
        correr("Flujo principal: pedido por $71000, mesa liberada y venta registrada", PruebasServicios::flujoPrincipal);
        correr("Valor limite: pedir todas las existencias deja el producto en 0", PruebasServicios::valorLimiteExistencias);
        correr("Existencias insuficientes se rechazan", PruebasServicios::existenciasInsuficientes);
        correr("Entregar un pedido que no esta listo se rechaza", PruebasServicios::entregarSinEstarListo);
        correr("El estado de un pedido no retrocede", PruebasServicios::estadoNoRetrocede);
        correr("No se puede cancelar un pedido entregado", PruebasServicios::cancelarEntregado);
        correr("Cancelar devuelve existencias y libera la mesa", PruebasServicios::cancelarRestauraInventario);
        correr("Una mesa con pedido activo no recibe otro pedido (RN-02)", PruebasServicios::mesaConPedidoActivo);
        correr("Una mesa disponible no permite crear pedidos", PruebasServicios::mesaNoReservada);
        correr("Un pedido sin productos no se confirma", PruebasServicios::pedidoVacio);
        correr("Codigo de producto duplicado se rechaza", PruebasServicios::codigoDuplicado);
        correr("Precio igual a cero se rechaza", PruebasServicios::precioCero);
        correr("Mesas fuera de 1 a 8 o repetidas se rechazan", PruebasServicios::validacionMesas);
        correr("Sin pedidos entregados no hay ventas", PruebasServicios::sinVentas);

        System.out.println();
        System.out.printf("Ejecutadas: %d | Aprobadas: %d | Fallidas: %d%n",
                          ejecutadas, ejecutadas - fallidas, fallidas);

        if (fallidas > 0) {
            System.exit(1);
        }
    }

    //pruebas

    private static void flujoPrincipal() throws Exception {
        Entorno e = new Entorno();
        e.mesas.reservar(1, CLIENTE);

        Pedido pedido = e.pedidos.iniciarPedido(1);
        e.pedidos.agregarProducto(pedido, 1, 2);
        e.pedidos.agregarProducto(pedido, 6, 3);
        e.pedidos.confirmarPedido(pedido);

        afirmar(pedido.calcularTotal() == 71000, "el total del pedido deberia ser 71000");

        e.pedidos.cambiarEstado(pedido.getCodigo(), EstadoPedido.LISTO);
        e.pedidos.cambiarEstado(pedido.getCodigo(), EstadoPedido.ENTREGADO);

        afirmar(e.mesas.buscar(1).isDisponible(), "la mesa deberia quedar disponible");
        afirmar(e.ventas.contarVentas() == 1, "deberia existir una venta");
        afirmar(e.ventas.calcularTotalVendido() == 71000, "el total vendido deberia ser 71000");
    }

    private static void valorLimiteExistencias() throws Exception {
        Entorno e = new Entorno();
        e.pedidoConfirmado(1, 1, 20);

        afirmar(e.productos.buscar(1).getExistencia() == 0, "la existencia deberia quedar en 0");
    }

    private static void existenciasInsuficientes() throws Exception {
        Entorno e = new Entorno();
        e.mesas.reservar(1, CLIENTE);
        Pedido pedido = e.pedidos.iniciarPedido(1);
        e.pedidos.agregarProducto(pedido, 1, 20);

        esperarError("No hay existencias suficientes", () -> e.pedidos.agregarProducto(pedido, 1, 1));
    }

    private static void entregarSinEstarListo() throws Exception {
        Entorno e = new Entorno();
        Pedido pedido = e.pedidoConfirmado(1, 1, 1);

        esperarError("Primero debe marcar el pedido como listo",
                     () -> e.pedidos.cambiarEstado(pedido.getCodigo(), EstadoPedido.ENTREGADO));
    }

    private static void estadoNoRetrocede() throws Exception {
        Entorno e = new Entorno();
        Pedido pedido = e.pedidoConfirmado(1, 1, 1);
        e.pedidos.cambiarEstado(pedido.getCodigo(), EstadoPedido.LISTO);

        esperarError("No se puede pasar de Listo a Pendiente",
                     () -> e.pedidos.cambiarEstado(pedido.getCodigo(), EstadoPedido.PENDIENTE));
    }

    private static void cancelarEntregado() throws Exception {
        Entorno e = new Entorno();
        Pedido pedido = e.pedidoConfirmado(1, 1, 1);
        e.pedidos.cambiarEstado(pedido.getCodigo(), EstadoPedido.LISTO);
        e.pedidos.cambiarEstado(pedido.getCodigo(), EstadoPedido.ENTREGADO);

        esperarError("No se puede cancelar un pedido entregado",
                     () -> e.pedidos.cancelar(pedido.getCodigo()));
    }

    private static void cancelarRestauraInventario() throws Exception {
        Entorno e = new Entorno();
        Pedido pedido = e.pedidoConfirmado(1, 1, 5);
        afirmar(e.productos.buscar(1).getExistencia() == 15, "tras confirmar deberian quedar 15");

        e.pedidos.cancelar(pedido.getCodigo());

        afirmar(e.productos.buscar(1).getExistencia() == 20, "tras cancelar deberian volver a 20");
        afirmar(e.mesas.buscar(1).isDisponible(), "la mesa deberia quedar disponible");
        afirmar(pedido.getEstado() == EstadoPedido.CANCELADO, "el pedido deberia quedar cancelado");
    }

    private static void mesaConPedidoActivo() throws Exception {
        Entorno e = new Entorno();
        e.pedidoConfirmado(1, 1, 1);

        esperarError("ya tiene un pedido activo", () -> e.pedidos.iniciarPedido(1));
    }

    private static void mesaNoReservada() throws Exception {
        Entorno e = new Entorno();

        esperarError("Primero debe reservarla", () -> e.pedidos.iniciarPedido(1));
    }

    private static void pedidoVacio() throws Exception {
        Entorno e = new Entorno();
        e.mesas.reservar(1, CLIENTE);
        Pedido pedido = e.pedidos.iniciarPedido(1);

        esperarError("al menos un producto", () -> e.pedidos.confirmarPedido(pedido));
    }

    private static void codigoDuplicado() throws Exception {
        Entorno e = new Entorno();

        esperarError("Ya existe un producto con el codigo 6",
                     () -> e.productos.registrarBebida(6, "Otra", "Repetida", 3000, 5, 300));
    }

    private static void precioCero() throws Exception {
        Entorno e = new Entorno();

        esperarError("mayor que cero",
                     () -> e.productos.registrarPlato(2, "Gratis", "Sin precio", 0, 5, true));

        // Limite: cualquier precio positivo es valido, aunque sea menor que 1.
        e.productos.registrarPlato(3, "Muestra", "Degustacion", 0.5, 5, true);
        afirmar(e.productos.buscar(3).getPrecio() == 0.5, "el precio 0.5 deberia aceptarse");
    }

    private static void validacionMesas() throws Exception {
        Entorno e = new Entorno();

        esperarError("entre 1 y 8", () -> e.mesas.registrar(9));
        esperarError("ya esta registrada", () -> e.mesas.registrar(1));
    }

    private static void sinVentas() throws Exception {
        Entorno e = new Entorno();
        e.pedidoConfirmado(1, 1, 1);

        esperarError("No se han registrado ventas", () -> e.ventas.listar());
    }



    private static void correr(String nombre, Prueba prueba) {
        ejecutadas++;
        try {
            prueba.ejecutar();
            System.out.println("[OK]    " + nombre);
        } catch (AssertionError ex) {
            fallidas++;
            System.out.println("[FALLO] " + nombre + " -> " + ex.getMessage());
        } catch (Exception ex) {
            fallidas++;
            System.out.println("[ERROR] " + nombre + " -> " + ex);
        }
    }

    private static void afirmar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }

    /** Verifica que la accion lance NegocioException con un mensaje que contenga el fragmento. */
    private static void esperarError(String fragmento, Accion accion) {
        try {
            accion.ejecutar();
        } catch (NegocioException ex) {
            afirmar(ex.getMessage().contains(fragmento),
                    "mensaje inesperado: \"" + ex.getMessage() + "\"");
            return;
        }
        throw new AssertionError("se esperaba un error que contuviera: \"" + fragmento + "\"");
    }

    /** Conjunto de repositorios y servicios limpios, con datos minimos de prueba. */
    private static class Entorno {

        final ProductoService productos;
        final MesaService mesas;
        final PedidoService pedidos;
        final VentaService ventas;

        Entorno() throws NegocioException {
            ProductoRepository productoRepository = new ProductoRepository();
            MesaRepository mesaRepository = new MesaRepository();
            PedidoRepository pedidoRepository = new PedidoRepository();
            VentaRepository ventaRepository = new VentaRepository();

            productos = new ProductoService(productoRepository);
            mesas = new MesaService(mesaRepository);
            ventas = new VentaService(ventaRepository);
            pedidos = new PedidoService(pedidoRepository, mesaRepository,
                                        productoRepository, ventaRepository);

            productos.registrarPlato(1, "Bandeja paisa", "Frijol, arroz y carne", 28000, 20, true);
            productos.registrarBebida(6, "Limonada", "Bebida fria de limon", 5000, 30, 400);
            mesas.registrar(1);
            mesas.registrar(2);
        }

        /** Reserva la mesa y deja registrado un pedido con un solo producto. */
        Pedido pedidoConfirmado(int mesa, int codigoProducto, int cantidad) throws NegocioException {
            mesas.reservar(mesa, CLIENTE);
            Pedido pedido = pedidos.iniciarPedido(mesa);
            pedidos.agregarProducto(pedido, codigoProducto, cantidad);
            pedidos.confirmarPedido(pedido);
            return pedido;
        }
    }
}
 