package model;

public class Plato extends Producto {

    private int tiempoPreparacion;

    public Plato(int codigo, String nombre, String descripcion, double precio, int tiempoPreparacion) {

        super(codigo, nombre, descripcion, precio);
        this.tiempoPreparacion = tiempoPreparacion;
    }

    public int getTiempoPreparacion() {
        return tiempoPreparacion;
    }

    public void setTiempoPreparacion(int tiempoPreparacion) {
        this.tiempoPreparacion = tiempoPreparacion;
    }

    @Override
    public String toString() {
        return super.toString() + "Tipo: Plato" + "Tiempo de preparación: " + tiempoPreparacion + " minutos";
    }
}

