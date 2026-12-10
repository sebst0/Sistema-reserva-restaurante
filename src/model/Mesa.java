
package model;

public class Mesa {

    private int numero;
    private EstadoMesa estado;

    public Mesa(int numero) {
        this.numero = numero;
        this.estado = EstadoMesa.DISPONIBLE;
    }

    public int getNumero() {
        return numero;
    }

    public EstadoMesa getEstado() {
        return estado;
    }

    public void setEstado(EstadoMesa estado) {
        this.estado = estado;
    }

    public boolean estaDisponible() {
        return estado == EstadoMesa.DISPONIBLE;
    }

    public void ocupar() {
        estado = EstadoMesa.OCUPADA;
    }

    public void liberar() {
        estado = EstadoMesa.DISPONIBLE;
    }

    @Override
    public String toString() {
        return "Mesa: " + numero + "Estado: " + estado;
    }
}

