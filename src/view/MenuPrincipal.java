package view;

/** Menu principal del sistema. Solo delega en las vistas de cada modulo. */
public class MenuPrincipal {

    private static final int OPCION_SALIR = 5;
    private static final String NOMBRE_SISTEMA = "FOODCONTROL";

    private final ProductoView productoView;
    private final MesaView mesaView;
    private final PedidoView pedidoView;
    private final VentaView ventaView;
    private final Consola consola;

    public MenuPrincipal(ProductoView productoView,
                         MesaView mesaView,
                         PedidoView pedidoView,
                         VentaView ventaView,
                         Consola consola) {

        this.productoView = productoView;
        this.mesaView = mesaView;
        this.pedidoView = pedidoView;
        this.ventaView = ventaView;
        this.consola = consola;
    }

    public void iniciar() {
        int opcion;

        do {
            consola.imprimirTitulo(NOMBRE_SISTEMA + " - SISTEMA DE RESTAURANTE");
            consola.imprimir("1. Gestionar productos");
            consola.imprimir("2. Gestionar mesas");
            consola.imprimir("3. Gestionar pedidos");
            consola.imprimir("4. Consultar ventas");
            consola.imprimir("5. Salir");

            opcion = consola.leerEnteroEntre("Seleccione una opcion: ", 1, OPCION_SALIR);

            switch (opcion) {
                case 1:
                    productoView.mostrarMenu();
                    break;
                case 2:
                    mesaView.mostrarMenu();
                    break;
                case 3:
                    pedidoView.mostrarMenu();
                    break;
                case 4:
                    ventaView.mostrarMenu();
                    break;
                default:
                    consola.imprimir("Gracias por utilizar " + NOMBRE_SISTEMA + ".");
            }

        } while (opcion != OPCION_SALIR);
    }
}
