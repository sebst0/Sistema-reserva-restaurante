package model;

/** Producto de la categoria platos del menu. */
public class Plato extends Producto {

    public static final String CATEGORIA = "PLATO";

    private final boolean esColombiano;

    public Plato(int codigo, String nombre, String descripcion,
                 double precio, int existencia, boolean esColombiano) {

        super(codigo, nombre, descripcion, precio, existencia);
        this.esColombiano = esColombiano;
    }

    public boolean isEsColombiano() {
        return esColombiano;
    }

    @Override
    public String getCategoria() {
        return CATEGORIA;
    }

    @Override
    public String describir() {
        String origen = esColombiano ? "colombiano" : "internacional";
        return super.describir() + " | Origen: " + origen;
    }
}
