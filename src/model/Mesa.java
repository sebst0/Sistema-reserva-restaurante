package model;

public class Mesa {

    private int numero;
    private String estado;

    public Mesa(int numero) {
        this.numero = numero;
        this.estado = EstadoMesa.DISPONIBLE;
    }

    public int getNumero() {
        return numero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean estaDisponible() {
        return estado.equals(EstadoMesa.DISPONIBLE);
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

