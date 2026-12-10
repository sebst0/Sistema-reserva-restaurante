package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Pedido de consumo asociado a una mesa. */
public class Pedido {

    private final int codigo;
    private final Mesa mesa;
    private final List<DetallePedido> detalles;
    private final LocalDate fecha;
    private EstadoPedido estado;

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

    public List<DetallePedido> getDetalles() {
        return Collections.unmodifiableList(detalles);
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

    public boolean isVacio() {
        return detalles.isEmpty();
    }

    public void agregarProducto(Producto producto, int cantidad) {
        detalles.add(new DetallePedido(producto, cantidad));
    }

    /** Cantidad de un producto ya incluida en este pedido. */
    public int cantidadDe(Producto producto) {
        int total = 0;
        for (DetallePedido detalle : detalles) {
            if (detalle.getProducto().equals(producto)) {
                total += detalle.getCantidad();
            }
        }
        return total;
    }

    public double calcularTotal() {
        double total = 0;
        for (DetallePedido detalle : detalles) {
            total += detalle.calcularSubtotal();
        }
        return total;
    }

    public String describir() {
        StringBuilder texto = new StringBuilder();
        texto.append("----------------------------------------\n");
        texto.append("Pedido: ").append(codigo).append('\n');
        texto.append("Mesa: ").append(mesa.getNumero()).append(" | Cliente: ").append(mesa.getCliente()).append('\n');
        texto.append("Fecha: ").append(fecha).append('\n');
        texto.append("Estado: ").append(estado.getEtiqueta()).append('\n');
        texto.append("Productos:\n");
        for (DetallePedido detalle : detalles) {
            texto.append(detalle.describir()).append('\n');
        }
        texto.append(String.format("TOTAL: $%.0f%n", calcularTotal()));
        texto.append("----------------------------------------");
        return texto.toString();
    }
}
