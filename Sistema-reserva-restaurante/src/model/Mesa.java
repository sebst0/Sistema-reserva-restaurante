
package model;

public class Mesa {

    private int numero;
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

    public void reservar(String cliente) {

        this.cliente = cliente;
        this.estado = EstadoMesa.OCUPADA;
    }

    public void liberar() {

        this.cliente = "";
        this.estado = EstadoMesa.DISPONIBLE;
    }

    public void mostrar() {

        System.out.println(
            "Mesa " + numero +
            " | " + estado +
            (isDisponible() ? "" : " | Cliente: " + cliente)
        );
    }
}
