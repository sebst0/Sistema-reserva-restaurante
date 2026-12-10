package model;

/** Linea de un pedido: un producto y la cantidad solicitada. */
public class DetallePedido {

    private final Producto producto;
    private final int cantidad;

    public DetallePedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double calcularSubtotal() {
        return producto.calcularSubtotal(cantidad);
    }

    public String describir() {
        return String.format(
            "  %dx %s = $%.0f",
            cantidad, producto.getNombre(), calcularSubtotal()
        );
    }
}
