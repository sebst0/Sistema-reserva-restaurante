package view;

import java.util.Scanner;

/**
 * Utilidades de entrada y salida por consola compartidas por todas las vistas.
 * Centraliza la lectura de datos para no duplicar el manejo de errores.
 */
public class Consola {

    private static final String TITULO_SEPARADOR = "======================================";

    private final Scanner scanner;

    public Consola() {
        this.scanner = new Scanner(System.in);
    }

    public void imprimir(String texto) {
        System.out.println(texto);
    }

    public void imprimirTitulo(String titulo) {
        System.out.println();
        System.out.println(TITULO_SEPARADOR);
        System.out.println(titulo);
        System.out.println(TITULO_SEPARADOR);
    }

    /** Lee un numero entero, repitiendo la pregunta mientras el dato sea invalido. */
    public int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero.");
            }
        }
    }

    /** Lee un numero entero dentro de un rango permitido. */
    public int leerEnteroEntre(String mensaje, int minimo, int maximo) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor >= minimo && valor <= maximo) {
                return valor;
            }
            System.out.println("El valor debe estar entre " + minimo + " y " + maximo + ".");
        }
    }

    /** Lee un numero decimal, repitiendo la pregunta mientras el dato sea invalido. */
    public double leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero valido.");
            }
        }
    }

    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    public String leerTextoObligatorio(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Este dato no puede estar vacio.");
        }
    }

    public boolean leerConfirmacion(String mensaje) {
        String respuesta = leerTextoObligatorio(mensaje + " (S/N): ");
        return respuesta.equalsIgnoreCase("S");
    }

    public void cerrar() {
        scanner.close();
    }
}
