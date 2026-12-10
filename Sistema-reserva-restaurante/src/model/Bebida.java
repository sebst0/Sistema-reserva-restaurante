
package model;

public class Bebida extends Producto {

    private int mililitros;

    public Bebida(int codigo, String nombre,
                  double precio, int cantidad,
                  int mililitros) {

        super(codigo, nombre, precio, cantidad);
        this.mililitros = mililitros;
    }

    public int getMililitros() {
        return mililitros;
    }

    @Override
    public void mostrar() {

        System.out.println(
            "[BEBIDA] " + getCodigo() +
            " | " + getNombre() +
            " | " + mililitros + " ml" +
            " | $" + getPrecio() +
            " | Existencias: " + getCantidad()
        );
    }
}
