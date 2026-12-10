package model;

/** Estado en el que puede encontrarse una mesa del restaurante. */
public enum EstadoMesa {

    DISPONIBLE("Disponible"),
    OCUPADA("Ocupada");

    private final String etiqueta;

    EstadoMesa(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }
}
