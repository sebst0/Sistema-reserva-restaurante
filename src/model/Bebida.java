package model;

/** Producto de la categoria bebidas del menu. */
public class Bebida extends Producto {

    public static final String CATEGORIA = "BEBIDA";

    private final int mililitros;

    public Bebida(int codigo, String nombre, String descripcion,
                  double precio, int existencia, int mililitros) {

        super(codigo, nombre, descripcion, precio, existencia);
        this.mililitros = mililitros;
    }

    public int getMililitros() {
        return mililitros;
    }

    @Override
    public String getCategoria() {
        return CATEGORIA;
    }

    @Override
    public String describir() {
        return super.describir() + " | Contenido: " + mililitros + " ml";
    }
}
