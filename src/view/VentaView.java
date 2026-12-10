package view;

import java.time.LocalDate;
import java.util.List;

import exception.NegocioException;
import model.Venta;
import service.VentaService;

/** Interaccion por consola para la consulta de ventas. */
public class VentaView {

    private static final int OPCION_VOLVER = 4;

    private final VentaService ventaService;
    private final Consola consola;

    public VentaView(VentaService ventaService, Consola consola) {
        this.ventaService = ventaService;
        this.consola = consola;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            consola.imprimirTitulo("CONSULTA DE VENTAS");
            consola.imprimir("1. Ver todas las ventas");
            consola.imprimir("2. Total vendido");
            consola.imprimir("3. Ventas del dia");
            consola.imprimir("4. Volver");

            opcion = consola.leerEnteroEntre("Seleccione una opcion: ", 1, OPCION_VOLVER);

            try {
                switch (opcion) {
                    case 1:
                        mostrarVentas(ventaService.listar(), "VENTAS REGISTRADAS");
                        break;
                    case 2:
                        mostrarResumenTotal();
                        break;
                    case 3:
                        mostrarVentasDelDia();
                        break;
                    default:
                        break;
                }
            } catch (NegocioException e) {
                consola.imprimir("Error: " + e.getMessage());
            }

        } while (opcion != OPCION_VOLVER);
    }

    private void mostrarVentas(List<Venta> ventas, String titulo) {
        consola.imprimir("");
        consola.imprimir("===== " + titulo + " =====");

        double total = 0;
        for (Venta venta : ventas) {
            consola.imprimir(venta.describir());
            total += venta.getTotal();
        }

        consola.imprimir("----------------------------------------");
        consola.imprimir(String.format("Ventas: %d | Total: $%.0f", ventas.size(), total));
    }

    private void mostrarResumenTotal() {
        int cantidad = ventaService.contarVentas();

        if (cantidad == 0) {
            consola.imprimir("No se han registrado ventas todavia.");
            return;
        }

        consola.imprimir("");
        consola.imprimir("Ventas registradas: " + cantidad);
        consola.imprimir(String.format("Total vendido: $%.0f", ventaService.calcularTotalVendido()));
    }

    private void mostrarVentasDelDia() throws NegocioException {
        LocalDate hoy = LocalDate.now();
        List<Venta> ventas = ventaService.listarPorFecha(hoy);

        mostrarVentas(ventas, "VENTAS DEL DIA " + hoy);
    }
}
