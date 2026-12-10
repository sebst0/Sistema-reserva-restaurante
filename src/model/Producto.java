package model;

/**
 * Producto del menu. Clase base abstracta de la jerarquia
 * Plato / Bebida. Concentra los datos y el comportamiento
 * comun y obliga a las subclases a definir su categoria.
 */
public abstract class Producto {

    private int codigo;
    private String nombre;
    private String descripcion;
    private double precio;
    private int existencia;

    protected Producto(int codigo, String nombre, String descripcion,
                       double precio, int existencia) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.existencia = existencia;
    }

    /** Categoria comercial del producto. Implementada en cada subclase. */
    public abstract String getCategoria();

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getExistencia() {
        return existencia;
    }

    public void setExistencia(int existencia) {
        this.existencia = existencia;
    }

    public boolean hayExistencia(int cantidad) {
        return existencia >= cantidad;
    }

    public void descontarExistencia(int cantidad) {
        if (cantidad < 0 || cantidad > existencia) {
            throw new IllegalArgumentException(
                "No se puede descontar " + cantidad + " unidades de " + nombre
            );
        }
        this.existencia -= cantidad;
    }

    public void reponerExistencia(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad a reponer no puede ser negativa");
        }
        this.existencia += cantidad;
    }

    public double calcularSubtotal(int cantidad) {
        return precio * cantidad;
    }

    /**
     * Representacion textual del producto. Las subclases la
     * sobrescriben para agregar sus datos propios.
     */
    public String describir() {
        return String.format(
            "[%s] Codigo: %d | %s | Precio: $%.0f | Existencias: %d",
            getCategoria(), codigo, nombre, precio, existencia
        );
    }
}
