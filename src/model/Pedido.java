
package model;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Pedido {

    private int codigo;
    private Mesa mesa;
    private ArrayList<DetallePedido> detalles;
    private EstadoPedido estado;
    private LocalDateTime fecha;

    public Pedido(int codigo, Mesa mesa) {
        this.codigo = codigo;
        this.mesa = mesa;
        this.detalles = new ArrayList<>();
        this.estado = EstadoPedido.PENDIENTE;
        this.fecha = LocalDateTime.now();
    }

    public int getCodigo() {
        return codigo;
    }

    public Mesa getMesa() {
        return mesa;
    }

    public ArrayList<DetallePedido> getDetalles() {
        return new ArrayList<>(detalles);
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void agregarDetalle(DetallePedido detalle) {
        detalles.add(detalle);
    }

    public double calcularTotal() {
        double total = 0;

        for (DetallePedido detalle : detalles) {
            total += detalle.calcularSubtotal();
        }

        return total;
    }

    public void cambiarEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public void cancelar() {
        this.estado = EstadoPedido.CANCELADO;
    }

    @Override
    public String toString() {
        return "Pedido: " + codigo + "Mesa: " + mesa.getNumero() + "Estado: " + estado + "Fecha: " + fecha + "Cantidad de productos: " + detalles.size() + "Total: $" + calcularTotal();
    }
}

