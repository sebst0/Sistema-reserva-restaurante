
package model;

public class Bebida extends Producto {

    private String tamano;

    public Bebida(int codigo, String nombre, String descripcion, double precio, String tamano) {

        super(codigo, nombre, descripcion, precio);
        this.tamano = tamano;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    @Override
    public String toString() {
        return super.toString() + "Tipo: Bebida" + "Tamaño: " + tamano;
    }
}
