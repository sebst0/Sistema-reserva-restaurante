package model;

/** Mesa fisica del restaurante y su estado de ocupacion. */
public class Mesa {

    private final int numero;
    private EstadoMesa estado;
    private String cliente;

    public Mesa(int numero) {
        this.numero = numero;
        this.estado = EstadoMesa.DISPONIBLE;
        this.cliente = "";
    }

    public int getNumero() {
        return numero;
    }

    public EstadoMesa getEstado() {
        return estado;
    }

    public String getCliente() {
        return cliente;
    }

    public boolean isDisponible() {
        return estado == EstadoMesa.DISPONIBLE;
    }

    /** Marca la mesa como ocupada por un cliente. */
    public void reservar(String cliente) {
        this.cliente = cliente;
        this.estado = EstadoMesa.OCUPADA;
    }

    /** Devuelve la mesa a estado disponible. */
    public void liberar() {
        this.cliente = "";
        this.estado = EstadoMesa.DISPONIBLE;
    }

    public String describir() {
        if (isDisponible()) {
            return String.format("Mesa %d | %s", numero, estado.getEtiqueta());
        }
        return String.format("Mesa %d | %s | Cliente: %s", numero, estado.getEtiqueta(), cliente);
    }
}
