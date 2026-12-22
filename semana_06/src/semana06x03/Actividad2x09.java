package semana06x03;


import java.util.Scanner;

public class Actividad2x09 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerNombreCompletoConTresPalabras(String mensaje) {
        String nombreCompleto;
        int primerEspacio;
        int segundoEspacio;

        do {
            System.out.print(mensaje);
            nombreCompleto = teclado.nextLine();

            primerEspacio = nombreCompleto.indexOf(' ');
            segundoEspacio = nombreCompleto.lastIndexOf(' ');

            if (primerEspacio <= 0
                    || segundoEspacio == primerEspacio
                    || segundoEspacio == nombreCompleto.length() - 1
                    || nombreCompleto.indexOf("  ") != -1) {

                System.out.println(
                    "Error: escribe tres palabras separadas por un solo espacio.");
            }

        } while (primerEspacio <= 0
                || segundoEspacio == primerEspacio
                || segundoEspacio == nombreCompleto.length() - 1
                || nombreCompleto.indexOf("  ") != -1);

        return nombreCompleto;
    }

    public static void main(String[] args) {

        String nombreCompleto = leerNombreCompletoConTresPalabras(
                "Escribe nombre, primer apellido y segundo apellido: ");

        int primerEspacio = nombreCompleto.indexOf(' ');
        int segundoEspacio = nombreCompleto.lastIndexOf(' ');

        String nombre = nombreCompleto.substring(0, primerEspacio);
        String apellido1 = nombreCompleto.substring(
                primerEspacio + 1, segundoEspacio);
        String apellido2 = nombreCompleto.substring(segundoEspacio + 1);

        System.out.println("\nFormato solicitado:");
        System.out.println(apellido1 + " " + apellido2 + ", " + nombre);

        char inicialNombre = nombre.charAt(0);
        char inicialApellido1 = apellido1.charAt(0);
        char inicialApellido2 = apellido2.charAt(0);

        String iniciales = ("" + inicialNombre
                + inicialApellido1 + inicialApellido2).toUpperCase();

        System.out.println("Iniciales: " + iniciales);

        teclado.close();
    }
}
