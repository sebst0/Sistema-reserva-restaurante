package service;

import java.util.List;

import exception.NegocioException;
import model.Mesa;
import repository.MesaRepository;

/** Reglas de negocio de las mesas del restaurante. */
public class MesaService {

    private static final int MESA_MINIMA = 1;
    private static final int MESA_MAXIMA = 8;

    private final MesaRepository repository;

    public MesaService(MesaRepository repository) {
        this.repository = repository;
    }

    public Mesa registrar(int numero) throws NegocioException {
        if (numero < MESA_MINIMA || numero > MESA_MAXIMA) {
            throw new NegocioException(
                "El numero de mesa debe estar entre " + MESA_MINIMA + " y " + MESA_MAXIMA + "."
            );
        }
        if (repository.buscarPorNumero(numero) != null) {
            throw new NegocioException("La mesa " + numero + " ya esta registrada.");
        }

        Mesa mesa = new Mesa(numero);
        repository.guardar(mesa);
        return mesa;
    }

    public void reservar(int numero, String cliente) throws NegocioException {
        if (cliente == null || cliente.trim().isEmpty()) {
            throw new NegocioException("El nombre del cliente no puede estar vacio.");
        }

        Mesa mesa = buscar(numero);

        if (!mesa.isDisponible()) {
            throw new NegocioException("La mesa " + numero + " ya esta ocupada.");
        }
        mesa.reservar(cliente.trim());
    }

    public void liberar(int numero) throws NegocioException {
        Mesa mesa = buscar(numero);
        if (mesa.isDisponible()) {
            throw new NegocioException("La mesa " + numero + " ya estaba disponible.");
        }
        mesa.liberar();
    }

    public Mesa buscar(int numero) throws NegocioException {
        Mesa mesa = repository.buscarPorNumero(numero);
        if (mesa == null) {
            throw new NegocioException("No existe la mesa " + numero + ".");
        }
        return mesa;
    }

    public List<Mesa> listar() {
        return repository.listarTodas();
    }
}
