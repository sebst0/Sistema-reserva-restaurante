
package view;

import exception.NegocioException;
import java.util.List;
import model.Mesa;
import service.MesaService;

/** Interaccion por consola para la gestion de mesas. */
public class MesaView {

    private static final int OPCION_VOLVER = 5;

    private final MesaService mesaService;
    private final Consola consola;

    public MesaView(MesaService mesaService, Consola consola) {
        this.mesaService = mesaService;
        this.consola = consola;
    }

    public void mostrarMenu() {
        int opcion;

        do {
            consola.imprimirTitulo("GESTION DE MESAS");
            consola.imprimir("1. Ver mesas");
            consola.imprimir("2. Reservar mesa");
            consola.imprimir("3. Liberar mesa");
            consola.imprimir("4. Registrar mesa");
            consola.imprimir("5. Volver");

            opcion = consola.leerEnteroEntre("Seleccione una opcion: ", 1, OPCION_VOLVER);

            try {
                switch (opcion) {
                    case 1:
                        mostrarMesas();
                        break;
                    case 2:
                        reservar();
                        break;
                    case 3:
                        liberar();
                        break;
                    case 4:
                        registrar();
                        break;
                    default:
                        break;
                }
            } catch (NegocioException e) {
                consola.imprimir("Error: " + e.getMessage());
            }

        } while (opcion != OPCION_VOLVER);
    }

    public void mostrarMesas() {
        List<Mesa> mesas = mesaService.listar();

        consola.imprimir("");
        consola.imprimir("===== MESAS =====");

        if (mesas.isEmpty()) {
            consola.imprimir("No hay mesas registradas.");
            return;
        }

        for (Mesa mesa : mesas) {
            consola.imprimir(mesa.describir());
        }
    }

    private void reservar() throws NegocioException {
        mostrarMesas();
        int numero = consola.leerEntero("Numero de mesa a reservar: ");
        String cliente = consola.leerTextoObligatorio("Nombre del cliente: ");

        mesaService.reservar(numero, cliente);
        consola.imprimir("Mesa " + numero + " reservada para " + cliente + ".");
    }

    private void liberar() throws NegocioException {
        mostrarMesas();
        int numero = consola.leerEntero("Numero de mesa a liberar: ");

        mesaService.liberar(numero);
        consola.imprimir("Mesa " + numero + " liberada correctamente.");
    }

    private void registrar() throws NegocioException {
        int numero = consola.leerEntero(
            "Numero de la nueva mesa (" + MesaService.MESA_MINIMA
            + " a " + MesaService.MESA_MAXIMA + "): "
        );

        mesaService.registrar(numero);
        consola.imprimir("Mesa " + numero + " registrada correctamente.");
    }
}