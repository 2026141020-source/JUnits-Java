package semana06x03;


import java.util.Scanner;

public class Actividad2x11 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerPalabra(String mensaje) {
        String palabra;

        do {
            System.out.print(mensaje);
            palabra = teclado.nextLine();

            if (palabra.isEmpty() || palabra.contains(" ")) {
                System.out.println(
                        "Error: debes escribir una palabra sin espacios en blanco.");
            }

        } while (palabra.isEmpty() || palabra.contains(" "));

        return palabra;
    }

    public static String invertirPalabra(String palabra) {
        String invertida = "";

        for (int i = palabra.length() - 1; i >= 0; i--) {
            invertida += palabra.charAt(i);
        }

        return invertida;
    }

    public static void main(String[] args) {

        String palabra = leerPalabra("Escribe una palabra: ");

        String invertida = invertirPalabra(palabra);

        System.out.println("Palabra invertida: " + invertida);

        if (palabra.equalsIgnoreCase(invertida)) {
            System.out.println("La palabra es palíndroma.");
        } else {
            System.out.println("La palabra no es palíndroma.");
        }

        teclado.close();
    }
}
