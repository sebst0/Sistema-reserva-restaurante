package repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import model.Pedido;

/** Almacenamiento en memoria de los pedidos. */
public class PedidoRepository {

    private final List<Pedido> pedidos;
    private int ultimoCodigo;

    public PedidoRepository() {
        this.pedidos = new ArrayList<>();
        this.ultimoCodigo = 0;
    }

    /** Codigo correlativo para el siguiente pedido. */
    public int siguienteCodigo() {
        return ultimoCodigo + 1;
    }

    public boolean guardar(Pedido pedido) {
        if (pedido == null || buscarPorCodigo(pedido.getCodigo()) != null) {
            return false;
        }
        pedidos.add(pedido);
        ultimoCodigo = Math.max(ultimoCodigo, pedido.getCodigo());
        return true;
    }

    public Pedido buscarPorCodigo(int codigo) {
        for (Pedido pedido : pedidos) {
            if (pedido.getCodigo() == codigo) {
                return pedido;
            }
        }
        return null;
    }

    public List<Pedido> listarTodos() {
        return Collections.unmodifiableList(new ArrayList<>(pedidos));
    }

    public boolean estaVacio() {
        return pedidos.isEmpty();
    }
}
