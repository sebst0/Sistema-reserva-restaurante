
package repository;

import java.util.ArrayList;
import model.Pedido;

public class PedidoRepository {

    private ArrayList<Pedido> pedidos;

    public PedidoRepository() {
        this.pedidos = new ArrayList<>();
    }

    public boolean guardar(Pedido pedido) {
        if (pedido == null || buscarPorCodigo(pedido.getCodigo()) != null) {
            return false;
        }

        pedidos.add(pedido);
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

    public ArrayList<Pedido> listarTodos() {
        return new ArrayList<>(pedidos);
    }

    public boolean actualizar(Pedido pedidoActualizado) {
        if (pedidoActualizado == null) {
            return false;
        }

        for (int i = 0; i < pedidos.size(); i++) {
            if (pedidos.get(i).getCodigo() == pedidoActualizado.getCodigo()) {
                pedidos.set(i, pedidoActualizado);
                return true;
            }
        }

        return false;
    }

    public boolean eliminar(int codigo) {
        Pedido pedido = buscarPorCodigo(codigo);

        if (pedido != null) {
            pedidos.remove(pedido);
            return true;
        }

        return false;
    }
}

