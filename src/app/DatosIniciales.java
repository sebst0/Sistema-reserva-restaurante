package app;

import exception.NegocioException;
import service.MesaService;
import service.ProductoService;

/**
 * Datos iniciales para poder probar el sistema sin registrar
 * todo manualmente en cada ejecucion.
 */
public final class DatosIniciales {

    private DatosIniciales() {
    }

    public static void cargar(ProductoService productoService, MesaService mesaService) {
        try {
            productoService.registrarPlato(1, "Bandeja paisa", "Frijol, arroz, carne y arepa", 28000, 20, true);
            productoService.registrarPlato(2, "Ajiaco santafetero", "Sopa de pollo y papa criolla", 25000, 20, true);
            productoService.registrarPlato(3, "Sancocho colombiano", "Sopa tradicional de res", 24000, 20, true);
            productoService.registrarPlato(4, "Lechona tolimense", "Cerdo relleno de arroz", 22000, 20, true);
            productoService.registrarPlato(5, "Arroz con pollo", "Arroz con pollo y verduras", 20000, 20, true);

            productoService.registrarBebida(6, "Limonada", "Bebida fria de limon", 5000, 30, 400);
            productoService.registrarBebida(7, "Jugo de mango", "Jugo natural de mango", 6000, 30, 400);
            productoService.registrarBebida(8, "Gaseosa", "Bebida gaseosa personal", 4000, 30, 350);
            productoService.registrarBebida(9, "Agua", "Botella de agua sin gas", 2500, 30, 600);
            productoService.registrarBebida(10, "Jugo de lulo", "Jugo natural de lulo", 6000, 30, 400);

            mesaService.registrar(1);
            mesaService.registrar(2);
            mesaService.registrar(3);
            mesaService.registrar(4);
            mesaService.registrar(5);
        } catch (NegocioException e) {
            throw new IllegalStateException("Error al cargar los datos iniciales: " + e.getMessage(), e);
        }
    }
}
