 import java.util.ArrayList;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Producto> productos = new ArrayList<>();
    static ArrayList<Mesa> mesas = new ArrayList<>();
    static ArrayList<Pedido> pedidos = new ArrayList<>();

    static int siguientePedido = 1;

    public static void main(String[] args) {

        cargarProductos();
        cargarMesas();

        int opcion;

        do {
            System.out.println("\n======================================");
            System.out.println("              GASTROGEST");
            System.out.println("       SISTEMA DE RESTAURANTE");
            System.out.println("======================================");
            System.out.println("1. Gestionar productos");
            System.out.println("2. Gestionar mesas");
            System.out.println("3. Registrar pedido");
            System.out.println("4. Consultar pedidos");
            System.out.println("5. Actualizar estado de pedido");
            System.out.println("6. Cancelar pedido");
            System.out.println("7. Consultar ventas");
            System.out.println("8. Salir");
            System.out.println("======================================");

            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {

                case 1:
                    gestionarProductos();
                    break;

                case 2:
                    gestionarMesas();
                    break;

                case 3:
                    registrarPedido();
                    break;

                case 4:
                    consultarPedidos();
                    break;

                case 5:
                    actualizarPedido();
                    break;

                case 6:
                    cancelarPedido();
                    break;

                case 7:
                    consultarVentas();
                    break;

                case 8:
                    System.out.println("Gracias por utilizar GASTROGEST.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 8);

        sc.close();
    }

    // =========================================
    // CARGAR PRODUCTOS
    // =========================================

    static void cargarProductos() {

        productos.add(new Plato(1, "Bandeja paisa", 28000, 20));
        productos.add(new Plato(2, "Ajiaco santafereño", 25000, 20));
        productos.add(new Plato(3, "Sancocho colombiano", 24000, 20));
        productos.add(new Plato(4, "Lechona tolimense", 22000, 20));
        productos.add(new Plato(5, "Arroz con pollo", 20000, 20));

        productos.add(new Bebida(6, "Limonada", 5000, 30, 400));
        productos.add(new Bebida(7, "Jugo de mango", 6000, 30, 400));
        productos.add(new Bebida(8, "Gaseosa", 4000, 30, 350));
        productos.add(new Bebida(9, "Agua", 2500, 30, 600));
        productos.add(new Bebida(10, "Jugo de lulo", 6000, 30, 400));
    }

    static void cargarMesas() {

        for (int i = 1; i <= 5; i++) {
            mesas.add(new Mesa(i));
        }
    }

    // =========================================
    // OPCION 1: GESTIONAR PRODUCTOS
    // =========================================

    static void gestionarProductos() {

        int opcion;

        do {
            System.out.println("\n========== PRODUCTOS ==========");
            System.out.println("1. Ver platos colombianos");
            System.out.println("2. Ver bebidas");
            System.out.println("3. Ver todos los productos");
            System.out.println("4. Volver");

            opcion = leerEntero("Seleccione: ");

            switch (opcion) {

                case 1:
                    System.out.println("\n===== PLATOS =====");

                    for (Producto p : productos) {
                        if (p instanceof Plato) {
                            p.mostrar();
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n===== BEBIDAS =====");

                    for (Producto p : productos) {
                        if (p instanceof Bebida) {
                            p.mostrar();
                        }
                    }
                    break;

                case 3:
                    mostrarProductos();
                    break;

                case 4:
                    break;

                default:
                    System.out.println("Opcion incorrecta.");
            }

        } while (opcion != 4);
    }

    static void mostrarProductos() {

        System.out.println("\n===== INVENTARIO =====");

        for (Producto p : productos) {
            p.mostrar();
        }
    }

    static Producto buscarProducto(int codigo) {

        for (Producto p : productos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }

        return null;
    }

    // =========================================
    // OPCION 2: GESTIONAR MESAS
    // =========================================

    static void gestionarMesas() {

        System.out.println("\n========== MESAS ==========");

        for (Mesa m : mesas) {
            m.mostrar();
        }

        System.out.println("\n1. Reservar mesa");
        System.out.println("2. Volver");

        int opcion = leerEntero("Seleccione: ");

        if (opcion == 1) {

            int numero = leerEntero("Numero de mesa: ");

            Mesa mesa = buscarMesa(numero);

            if (mesa == null) {
                System.out.println("La mesa no existe.");
                return;
            }

            if (!mesa.isDisponible()) {
                System.out.println("Esta mesa ya esta ocupada.");
                return;
            }

            String cliente = leerTexto("Nombre del cliente: ");

            if (cliente.trim().isEmpty()) {
                System.out.println("El nombre no puede estar vacio.");
                return;
            }

            mesa.reservar(cliente);

            System.out.println("Mesa reservada correctamente.");
        }
    }

    static Mesa buscarMesa(int numero) {

        for (Mesa m : mesas) {
            if (m.getNumero() == numero) {
                return m;
            }
        }

        return null;
    }

    // =========================================
    // OPCION 3: REGISTRAR PEDIDO
    // =========================================

    static void registrarPedido() {

        System.out.println("\n========== REGISTRAR PEDIDO ==========");

        for (Mesa m : mesas) {
            m.mostrar();
        }

        int numeroMesa = leerEntero("Seleccione la mesa: ");

        Mesa mesa = buscarMesa(numeroMesa);

        if (mesa == null) {
            System.out.println("Mesa inexistente.");
            return;
        }

        if (mesa.isDisponible()) {
            System.out.println("Primero debe reservar la mesa.");
            return;
        }

        Pedido pedido = new Pedido(siguientePedido, mesa);

        int codigo;
        int cantidad;

        do {

            mostrarProductos();

            codigo = leerEntero(
                "\nIngrese el codigo del producto (0 para terminar): "
            );

            if (codigo == 0) {
                break;
            }

            Producto producto = buscarProducto(codigo);

            if (producto == null) {
                System.out.println("Producto inexistente.");
                continue;
            }

            cantidad = leerEntero("Cantidad: ");

            if (cantidad <= 0) {
                System.out.println("Cantidad invalida.");
                continue;
            }

            if (cantidad > producto.getCantidad()) {
                System.out.println("No hay suficientes existencias.");
                continue;
            }

            pedido.agregarProducto(producto, cantidad);

            producto.setCantidad(
                producto.getCantidad() - cantidad
            );

            System.out.println("Producto agregado al pedido.");

        } while (codigo != 0);

        if (pedido.getDetalles().isEmpty()) {
            System.out.println("No se registro ningun producto.");
            return;
        }

        pedidos.add(pedido);

        siguientePedido++;

        System.out.println("\nPedido registrado correctamente.");
        pedido.mostrar();
    }

    // =========================================
    // OPCION 4: CONSULTAR PEDIDOS
    // =========================================

    static void consultarPedidos() {

        System.out.println("\n========== PEDIDOS ==========");

        if (pedidos.isEmpty()) {
            System.out.println("No existen pedidos registrados.");
            return;
        }

        for (Pedido p : pedidos) {
            p.mostrar();
        }
    }

    static Pedido buscarPedido(int codigo) {

        for (Pedido p : pedidos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }

        return null;
    }

    // =========================================
    // OPCION 5: ACTUALIZAR ESTADO
    // =========================================

    static void actualizarPedido() {

        consultarPedidos();

        int codigo = leerEntero(
            "\nIngrese el codigo del pedido: "
        );

        Pedido pedido = buscarPedido(codigo);

        if (pedido == null) {
            System.out.println("Pedido no encontrado.");
            return;
        }

        if (pedido.getEstado().equals("CANCELADO") ||
            pedido.getEstado().equals("ENTREGADO")) {

            System.out.println("El pedido ya esta finalizado.");
            return;
        }

        System.out.println("\nEstados disponibles:");
        System.out.println("1. Pendiente");
        System.out.println("2. En preparacion");
        System.out.println("3. Listo");
        System.out.println("4. Entregado");

        int opcion = leerEntero("Seleccione el nuevo estado: ");

        switch (opcion) {

            case 1:
                pedido.setEstado("PENDIENTE");
                break;

            case 2:
                pedido.setEstado("EN PREPARACION");
                break;

            case 3:
                pedido.setEstado("LISTO");
                break;

            case 4:
                if (!pedido.getEstado().equals("LISTO")) {
                    System.out.println(
                        "Primero debe marcar el pedido como listo."
                    );
                    return;
                }

                pedido.setEstado("ENTREGADO");
                pedido.getMesa().liberar();
                break;

            default:
                System.out.println("Estado incorrecto.");
                return;
        }

        System.out.println("Estado actualizado correctamente.");
    }

    // =========================================
    // OPCION 6: CANCELAR PEDIDO
    // =========================================

    static void cancelarPedido() {

        consultarPedidos();

        int codigo = leerEntero(
            "\nCodigo del pedido que desea cancelar: "
        );

        Pedido pedido = buscarPedido(codigo);

        if (pedido == null) {
            System.out.println("Pedido no encontrado.");
            return;
        }

        if (pedido.getEstado().equals("CANCELADO") ||
            pedido.getEstado().equals("ENTREGADO")) {

            System.out.println(
                "No se puede cancelar este pedido."
            );
            return;
        }

        for (DetallePedido d : pedido.getDetalles()) {

            Producto p = d.getProducto();

            p.setCantidad(
                p.getCantidad() + d.getCantidad()
            );
        }

        pedido.setEstado("CANCELADO");

        pedido.getMesa().liberar();

        System.out.println("Pedido cancelado correctamente.");
        System.out.println("La mesa ha sido liberada.");
        System.out.println("El inventario ha sido restaurado.");
    }

    // =========================================
    // OPCION 7: CONSULTAR VENTAS
    // =========================================

    static void consultarVentas() {

        System.out.println("\n========== VENTAS DEL DIA ==========");

        LocalDate hoy = LocalDate.now();

        double totalVentas = 0;
        int cantidadPedidos = 0;

        for (Pedido p : pedidos) {

            if (p.getFecha().equals(hoy) &&
                p.getEstado().equals("ENTREGADO")) {

                totalVentas += p.calcularTotal();
                cantidadPedidos++;

                System.out.println(
                    "Pedido " + p.getCodigo() +
                    " - $" + p.calcularTotal()
                );
            }
        }

        System.out.println("-----------------------------------");
        System.out.println("Fecha: " + hoy);
        System.out.println("Pedidos entregados: " + cantidadPedidos);
        System.out.println("Total de ventas: $" + totalVentas);
        System.out.println("===================================");
    }

    // =========================================
    // METODOS PARA LEER DATOS
    // =========================================

    static int leerEntero(String mensaje) {

        while (true) {

            System.out.print(mensaje);

            try {
                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero.");
            }
        }
    }

    static String leerTexto(String mensaje) {

        System.out.print(mensaje);

        return sc.nextLine();
    }
}

// =============================================
// CLASE PADRE: PRODUCTO
// =============================================

class Producto {

    private int codigo;
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(int codigo, String nombre,
                    double precio, int cantidad) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void mostrar() {
        System.out.println(
            codigo + " | " + nombre +
            " | $" + precio +
            " | Existencias: " + cantidad
        );
    }
}

// =============================================
// CLASE PLATO
// =============================================

class Plato extends Producto {

    public Plato(int codigo, String nombre,
                 double precio, int cantidad) {

        super(codigo, nombre, precio, cantidad);
    }

    @Override
    public void mostrar() {

        System.out.println(
            "[PLATO] " + getCodigo() +
            " | " + getNombre() +
            " | $" + getPrecio() +
            " | Existencias: " + getCantidad()
        );
    }
}

// =============================================
// CLASE BEBIDA
// =============================================

class Bebida extends Producto {

    private int mililitros;

    public Bebida(int codigo, String nombre,
                  double precio, int cantidad,
                  int mililitros) {

        super(codigo, nombre, precio, cantidad);

        this.mililitros = mililitros;
    }

    public int getMililitros() {
        return mililitros;
    }

    @Override
    public void mostrar() {

        System.out.println(
            "[BEBIDA] " + getCodigo() +
            " | " + getNombre() +
            " | " + mililitros + " ml" +
            " | $" + getPrecio() +
            " | Existencias: " + getCantidad()
        );
    }
}

// =============================================
// CLASE MESA
// =============================================

class Mesa {

    private int numero;
    private boolean disponible;
    private String cliente;

    public Mesa(int numero) {

        this.numero = numero;
        this.disponible = true;
        this.cliente = "";
    }

    public int getNumero() {
        return numero;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void reservar(String cliente) {

        this.cliente = cliente;
        this.disponible = false;
    }

    public void liberar() {

        this.cliente = "";
        this.disponible = true;
    }

    public void mostrar() {

        System.out.println(
            "Mesa " + numero +
            " | " +
            (disponible ? "DISPONIBLE" : "OCUPADA") +
            (disponible ? "" : " | Cliente: " + cliente)
        );
    }
}

// =============================================
// CLASE DETALLE PEDIDO
// =============================================

class DetallePedido {

    private Producto producto;
    private int cantidad;

    public DetallePedido(Producto producto, int cantidad) {

        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    public void mostrar() {

        System.out.println(
            producto.getNombre() +
            " x " + cantidad +
            " = $" + calcularSubtotal()
        );
    }
}

// =============================================
// CLASE PEDIDO
// =============================================

class Pedido {

    private int codigo;
    private Mesa mesa;
    private ArrayList<DetallePedido> detalles;
    private String estado;
    private LocalDate fecha;

    public Pedido(int codigo, Mesa mesa) {

        this.codigo = codigo;
        this.mesa = mesa;
        this.detalles = new ArrayList<>();
        this.estado = "PENDIENTE";
        this.fecha = LocalDate.now();
    }

    public int getCodigo() {
        return codigo;
    }

    public Mesa getMesa() {
        return mesa;
    }

    public ArrayList<DetallePedido> getDetalles() {
        return detalles;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void agregarProducto(Producto producto, int cantidad) {

        detalles.add(new DetallePedido(producto, cantidad));
    }

    public double calcularTotal() {

        double total = 0;

        for (DetallePedido d : detalles) {
            total += d.calcularSubtotal();
        }

        return total;
    }

    public void mostrar() {

        System.out.println("\n--------------------------------");
        System.out.println("Pedido: " + codigo);
        System.out.println("Mesa: " + mesa.getNumero());
        System.out.println("Fecha: " + fecha);
        System.out.println("Estado: " + estado);
        System.out.println("Productos:");

        for (DetallePedido d : detalles) {
            d.mostrar();
        }

        System.out.println("TOTAL: $" + calcularTotal());
        System.out.println("--------------------------------");
    }
}

