
package model;

import java.util.ArrayList;
import java.time.LocalDate;

public class Pedido {

    private int codigo;
    private Mesa mesa;
    private ArrayList<DetallePedido> detalles;
    private EstadoPedido estado;
    private LocalDate fecha;

    public Pedido(int codigo, Mesa mesa) {

        this.codigo = codigo;
        this.mesa = mesa;
        this.detalles = new ArrayList<>();
        this.estado = EstadoPedido.PENDIENTE;
        this.fecha = LocalDate.now();
    }

    public int getCodigo() {
        return codigo;
    }

    public Mesa getMesa() {
        return mesa;
    }

    public ArrayList<DetallePedido> getDetalles() {
        return detalles;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void agregarProducto(Producto producto, int cantidad) {

        detalles.add(
            new DetallePedido(producto, cantidad)
        );
    }

    public double calcularTotal() {

        double total = 0;

        for (DetallePedido d : detalles) {

            total += d.calcularSubtotal();
        }

        return total;
    }

    public void mostrar() {

        System.out.println("\n--------------------------------");
        System.out.println("Pedido: " + codigo);
        System.out.println("Mesa: " + mesa.getNumero());
        System.out.println("Fecha: " + fecha);
        System.out.println("Estado: " + estado);
        System.out.println("Productos:");

        for (DetallePedido d : detalles) {

            d.mostrar();
        }

        System.out.println("TOTAL: $" + calcularTotal());
        System.out.println("--------------------------------");
    }
}
