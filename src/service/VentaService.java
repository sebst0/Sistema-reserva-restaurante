package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import exception.NegocioException;
import model.Venta;
import repository.VentaRepository;

/** Consultas y totales sobre las ventas registradas. */
public class VentaService {

    private final VentaRepository repository;

    public VentaService(VentaRepository repository) {
        this.repository = repository;
    }

    public List<Venta> listar() throws NegocioException {
        if (repository.estaVacio()) {
            throw new NegocioException("No se han registrado ventas todavia.");
        }
        return repository.listarTodas();
    }

    public List<Venta> listarPorFecha(LocalDate fecha) throws NegocioException {
        if (fecha == null) {
            throw new NegocioException("Debe indicar una fecha.");
        }

        List<Venta> resultado = new ArrayList<>();
        for (Venta venta : repository.listarTodas()) {
            if (venta.getFecha().equals(fecha)) {
                resultado.add(venta);
            }
        }

        if (resultado.isEmpty()) {
            throw new NegocioException("No hay ventas registradas para la fecha " + fecha + ".");
        }
        return resultado;
    }

    public double calcularTotalVendido() {
        double total = 0;
        for (Venta venta : repository.listarTodas()) {
            total += venta.getTotal();
        }
        return total;
    }

    public double calcularTotalPorFecha(LocalDate fecha) {
        double total = 0;
        for (Venta venta : repository.listarTodas()) {
            if (venta.getFecha().equals(fecha)) {
                total += venta.getTotal();
            }
        }
        return total;
    }

    public int contarVentas() {
        return repository.listarTodas().size();
    }
}
