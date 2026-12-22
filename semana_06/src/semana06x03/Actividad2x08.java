package semana06x03;


import java.util.Scanner;

public class Actividad2x08 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerNombreCompletoConDosPalabras(String mensaje) {
        String nombreCompleto;
        int posicionEspacio;

        do {
            System.out.print(mensaje);
            nombreCompleto = teclado.nextLine();

            posicionEspacio = nombreCompleto.indexOf(' ');

            if (posicionEspacio <= 0
                    || posicionEspacio != nombreCompleto.lastIndexOf(' ')
                    || posicionEspacio == nombreCompleto.length() - 1) {

                System.out.println(
                    "Error: escribe un nombre y un apellido separados por un único espacio.");
            }

        } while (posicionEspacio <= 0
                || posicionEspacio != nombreCompleto.lastIndexOf(' ')
                || posicionEspacio == nombreCompleto.length() - 1);

        return nombreCompleto;
    }

    public static void main(String[] args) {

        String nombre1 = leerNombreCompletoConDosPalabras(
                "Escribe el primer nombre completo: ");

        String nombre2 = leerNombreCompletoConDosPalabras(
                "Escribe el segundo nombre completo: ");

        int espacio1 = nombre1.indexOf(' ');
        int espacio2 = nombre2.indexOf(' ');

        String pila1 = nombre1.substring(0, espacio1);
        String apellido1 = nombre1.substring(espacio1 + 1);

        String pila2 = nombre2.substring(0, espacio2);
        String apellido2 = nombre2.substring(espacio2 + 1);

        String resultado1 = pila1 + " " + apellido2;
        String resultado2 = pila2 + " " + apellido1;

        System.out.println("\nNombres completos con apellidos intercambiados:");
        System.out.println(resultado1);
        System.out.println(resultado2);

        teclado.close();
    }
}
