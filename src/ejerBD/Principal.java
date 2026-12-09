package ejerBD;

import java.util.Scanner;

/**
 * Punto de entrada, menu principal CRUD y lectura validada desde consola.
 */
public class Principal {

    private static final Scanner TECLADO = new Scanner(System.in);

    /**
     * Lee un numero entero desde consola reintentando ante entradas invalidas.
     */
    public static int leerEntero(String mensaje) {
        while (true) {
            System.out.println(mensaje);
            String linea = TECLADO.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero valido.");
            }
        }
    }

    /**
     * Lee una edad valida (entre 1 y 150) desde consola.
     */
    public static int leerEdad(String mensaje) {
        while (true) {
            int edad = leerEntero(mensaje);
            if (edad > 0 && edad <= 150) {
                return edad;
            }
            System.out.println("Debe ingresar una edad valida (entre 1 y 150).");
        }
    }

    /**
     * Lee una cadena no vacia desde consola.
     */
    public static String leerTexto(String mensaje) {
        while (true) {
            System.out.println(mensaje);
            String texto = TECLADO.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El campo no puede estar vacio.");
        }
    }

    /**
     * Lee una confirmacion S/N desde consola.
     */
    public static boolean leerConfirmacion(String mensaje) {
        while (true) {
            System.out.println(mensaje);
            String respuesta = TECLADO.nextLine().trim().toUpperCase();
            if (respuesta.equals("S") || respuesta.equals("SI")) {
                return true;
            }
            if (respuesta.equals("N") || respuesta.equals("NO")) {
                return false;
            }
            System.out.println("Responda con S (si) o N (no).");
        }
    }

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n=============================");
            System.out.println("      MENU CRUD ALUMNOS      ");
            System.out.println("=============================");
            System.out.println("1. Mostrar alumnos (Leer)");
            System.out.println("2. Agregar alumno (Insertar)");
            System.out.println("3. Modificar alumno (Update)");
            System.out.println("4. Eliminar alumno (Delete)");
            System.out.println("5. Salir");

            opcion = leerEntero("Elija una opcion:");
            switch (opcion) {
                case 1:
                    Leer.leerTabla();
                    break;
                case 2:
                    Insertar.ins();
                    break;
                case 3:
                    Modificar.mod();
                    break;
                case 4:
                    Eliminar.eli();
                    break;
                case 5:
                    System.out.println("Programa finalizado.");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
                    break;
            }
        } while (opcion != 5);

        TECLADO.close();
    }
}
