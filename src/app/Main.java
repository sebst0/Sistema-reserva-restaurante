package app;

import repository.MesaRepository;
import repository.PedidoRepository;
import repository.ProductoRepository;
import repository.VentaRepository;
import service.MesaService;
import service.PedidoService;
import service.ProductoService;
import service.VentaService;
import view.Consola;
import view.MenuPrincipal;
import view.MesaView;
import view.PedidoView;
import view.ProductoView;
import view.VentaView;

/**
 * Punto de entrada del sistema. Se encarga unicamente de crear las
 * dependencias y conectar las capas. No contiene reglas de negocio
 * ni logica de presentacion.
 */
public class Main {

    public static void main(String[] args) {

        ProductoRepository productoRepository = new ProductoRepository();
        MesaRepository mesaRepository = new MesaRepository();
        PedidoRepository pedidoRepository = new PedidoRepository();
        VentaRepository ventaRepository = new VentaRepository();

        ProductoService productoService = new ProductoService(productoRepository);
        MesaService mesaService = new MesaService(mesaRepository);
        VentaService ventaService = new VentaService(ventaRepository);
        PedidoService pedidoService = new PedidoService(
            pedidoRepository, mesaRepository, productoRepository, ventaRepository
        );

        DatosIniciales.cargar(productoService, mesaService);

        Consola consola = new Consola();

        ProductoView productoView = new ProductoView(productoService, consola);
        MesaView mesaView = new MesaView(mesaService, consola);
        PedidoView pedidoView = new PedidoView(pedidoService, productoService, mesaService, consola);
        VentaView ventaView = new VentaView(ventaService, consola);

        MenuPrincipal menu = new MenuPrincipal(
            productoView, mesaView, pedidoView, ventaView, consola
        );

        menu.iniciar();
        consola.cerrar();
    }
}
