package model;

import java.time.LocalDate;

/** Venta generada cuando un pedido se entrega. */
public class Venta {

    private final int codigo;
    private final Pedido pedido;
    private final LocalDate fecha;
    private final double total;

    public Venta(int codigo, Pedido pedido) {
        this.codigo = codigo;
        this.pedido = pedido;
        this.fecha = pedido.getFecha();
        this.total = pedido.calcularTotal();
    }

    public int getCodigo() {
        return codigo;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public double getTotal() {
        return total;
    }

    public String describir() {
        return String.format(
            "Venta %d | Pedido %d | Mesa %d | Fecha: %s | Total: $%.0f",
            codigo, pedido.getCodigo(), pedido.getMesa().getNumero(), fecha, total
        );
    }
}
