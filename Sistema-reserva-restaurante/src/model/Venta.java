
package model;

import java.time.LocalDate;

public class Venta {

    private int codigo;
    private Pedido pedido;
    private LocalDate fecha;
    private double total;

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

    public void mostrar() {

        System.out.println("\n===== VENTA =====");
        System.out.println("Codigo: " + codigo);
        System.out.println("Pedido: " + pedido.getCodigo());
        System.out.println("Fecha: " + fecha);
        System.out.println("Total: $" + total);
    }
}
