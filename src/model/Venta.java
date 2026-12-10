package model;

import java.time.LocalDateTime;

public class Venta {

    private int codigo;
    private Pedido pedido;
    private double total;
    private LocalDateTime fecha;

    public Venta(int codigo, Pedido pedido) {
        this.codigo = codigo;
        this.pedido = pedido;
        this.total = pedido.calcularTotal();
        this.fecha = LocalDateTime.now();
    }

    public int getCodigo() {
        return codigo;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public double getTotal() {
        return total;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "Venta: " + codigo + "Pedido: " + pedido.getCodigo() + "Mesa: " + pedido.getMesa().getNumero() + "Total: $" + total + "Fecha: " + fecha;
    }
}