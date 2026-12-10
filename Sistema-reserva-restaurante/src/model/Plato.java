

package model;

public class Plato extends Producto {

    public Plato(int codigo, String nombre,
                 double precio, int cantidad) {

        super(codigo, nombre, precio, cantidad);
    }

    @Override
    public void mostrar() {

        System.out.println(
            "[PLATO] " + getCodigo() +
            " | " + getNombre() +
            " | $" + getPrecio() +
            " | Existencias: " + getCantidad()
        );
    }
}

