
package model;

import java.util.ArrayList;
import java.util.Date;

public class Pedido {

    private int codigo;
    private Mesa mesa;
    private ArrayList<DetallePedido> detalles;
    private String estado;
    private Date fecha;

    public Pedido(int codigo, Mesa mesa) {
        this.codigo = codigo;
        this.mesa = mesa;
        this.detalles = new ArrayList<>();
        this.estado = EstadoPedido.PENDIENTE;
        this.fecha = new Date();
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Mesa getMesa() {
        return mesa;
    }

    public void setMesa(Mesa mesa) {
        this.mesa = mesa;
    }

    public ArrayList<DetallePedido> getDetalles() {
        return detalles;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFecha() {
        return fecha;
    }

    public void agregarDetalle(DetallePedido detalle) {
        detalles.add(detalle);
    }

    public void eliminarDetalle(DetallePedido detalle) {
        detalles.remove(detalle);
    }
}

