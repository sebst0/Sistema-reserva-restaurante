package service;

import exception.NegocioException;
import java.util.List;
import model.DetallePedido;
import model.EstadoPedido;
import model.Mesa;
import model.Pedido;
import model.Producto;
import model.Venta;
import repository.MesaRepository;
import repository.PedidoRepository;
import repository.ProductoRepository;
import repository.VentaRepository;


 // Reglas de negocio de los pedidos: 

public class PedidoService {

    private static final int CANTIDAD_MINIMA = 1;

    private final PedidoRepository pedidoRepository;
    private final MesaRepository mesaRepository;
    private final ProductoRepository productoRepository;
    private final VentaRepository ventaRepository;

    public PedidoService(PedidoRepository pedidoRepository,
                         MesaRepository mesaRepository,
                         ProductoRepository productoRepository,
                         VentaRepository ventaRepository) {

        this.pedidoRepository = pedidoRepository;
        this.mesaRepository = mesaRepository;
        this.productoRepository = productoRepository;
        this.ventaRepository = ventaRepository;
    }

    /**
     * Crea un pedido en memoria asociado a una mesa reservada.
     * RN-02: una mesa con un pedido activo no puede recibir otro pedido.
     */
    public Pedido iniciarPedido(int numeroMesa) throws NegocioException {
        Mesa mesa = mesaRepository.buscarPorNumero(numeroMesa);

        if (mesa == null) {
            throw new NegocioException("No existe la mesa " + numeroMesa + ".");
        }
        if (mesa.isDisponible()) {
            throw new NegocioException(
                "La mesa " + numeroMesa + " esta disponible. Primero debe reservarla."
            );
        }

        Pedido activo = buscarPedidoActivo(mesa);
        if (activo != null) {
            throw new NegocioException(
                "La mesa " + numeroMesa + " ya tiene un pedido activo (pedido "
                + activo.getCodigo() + ")."
            );
        }

        return new Pedido(pedidoRepository.siguienteCodigo(), mesa);
    }

    public void agregarProducto(Pedido pedido, int codigoProducto, int cantidad)
                                throws NegocioException {

        if (pedido == null) {
            throw new NegocioException("Debe iniciar un pedido antes de agregar productos.");
        }
        if (cantidad < CANTIDAD_MINIMA) {
            throw new NegocioException("La cantidad debe ser mayor que cero.");
        }

        Producto producto = productoRepository.buscarPorCodigo(codigoProducto);

        if (producto == null) {
            throw new NegocioException("No existe un producto con el codigo " + codigoProducto + ".");
        }

        int solicitado = pedido.cantidadDe(producto) + cantidad;

        if (!producto.hayExistencia(solicitado)) {
            throw new NegocioException(
                "No hay existencias suficientes de " + producto.getNombre()
                + ". Disponibles: " + producto.getExistencia() + "."
            );
        }

        pedido.agregarProducto(producto, cantidad);
    }

    /**
     * Valida el pedido completo
     */
    public void confirmarPedido(Pedido pedido) throws NegocioException {
        if (pedido == null) {
            throw new NegocioException("No hay un pedido para confirmar.");
        }
        if (pedido.isVacio()) {
            throw new NegocioException(
                "El pedido debe tener al menos un producto para poder registrarse."
            );
        }

        for (DetallePedido detalle : pedido.getDetalles()) {
            if (!detalle.getProducto().hayExistencia(detalle.getCantidad())) {
                throw new NegocioException(
                    "No hay existencias suficientes de " + detalle.getProducto().getNombre() + "."
                );
            }
        }

        for (DetallePedido detalle : pedido.getDetalles()) {
            detalle.getProducto().descontarExistencia(detalle.getCantidad());
        }

        pedidoRepository.guardar(pedido);
    }

    public List<Pedido> listar() {
        return pedidoRepository.listarTodos();
    }

    public Pedido buscar(int codigo) throws NegocioException {
        Pedido pedido = pedidoRepository.buscarPorCodigo(codigo);
        if (pedido == null) {
            throw new NegocioException("No existe el pedido " + codigo + ".");
        }
        return pedido;
    }

     
    public void cambiarEstado(int codigo, EstadoPedido nuevoEstado) throws NegocioException {
        Pedido pedido = buscar(codigo);

        if (nuevoEstado == null) {
            throw new NegocioException("Debe indicar el nuevo estado del pedido.");
        }
        if (nuevoEstado == EstadoPedido.CANCELADO) {
            cancelar(codigo);
            return;
        }
        if (pedido.getEstado().esFinal()) {
            throw new NegocioException(
                "El pedido " + codigo + " ya esta " + pedido.getEstado().getEtiqueta().toLowerCase() + "."
            );
        }
        if (nuevoEstado.ordinal() <= pedido.getEstado().ordinal()) {
            throw new NegocioException(
                "No se puede pasar de " + pedido.getEstado().getEtiqueta()
                + " a " + nuevoEstado.getEtiqueta() + "."
            );
        }
        if (nuevoEstado == EstadoPedido.ENTREGADO && pedido.getEstado() != EstadoPedido.LISTO) {
            throw new NegocioException("Primero debe marcar el pedido como listo.");
        }

        pedido.setEstado(nuevoEstado);

        if (nuevoEstado == EstadoPedido.ENTREGADO) {
            liberarMesaSiCorresponde(pedido.getMesa());
            ventaRepository.guardar(new Venta(ventaRepository.siguienteCodigo(), pedido));
        }
    }

    /**
     * Cancela un pedido no finalizado, devuelve las existencias al
     * inventario y libera la mesa si no tiene otros pedidos activos (RN-04).
     */
    public void cancelar(int codigo) throws NegocioException {
        Pedido pedido = buscar(codigo);

        if (pedido.getEstado().esFinal()) {
            throw new NegocioException(
                "No se puede cancelar un pedido " + pedido.getEstado().getEtiqueta().toLowerCase() + "."
            );
        }

        for (DetallePedido detalle : pedido.getDetalles()) {
            detalle.getProducto().reponerExistencia(detalle.getCantidad());
        }

        pedido.setEstado(EstadoPedido.CANCELADO);
        liberarMesaSiCorresponde(pedido.getMesa());
    }

    private Pedido buscarPedidoActivo(Mesa mesa) {
        for (Pedido pedido : pedidoRepository.listarTodos()) {
            boolean esDeLaMesa = pedido.getMesa().getNumero() == mesa.getNumero();
            if (esDeLaMesa && !pedido.getEstado().esFinal()) {
                return pedido;
            }
        }
        return null;
    }

    private void liberarMesaSiCorresponde(Mesa mesa) {
        if (buscarPedidoActivo(mesa) == null) {
            mesa.liberar();
        }
    }
}
