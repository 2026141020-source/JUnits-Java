package semana06x03;


import java.util.Scanner;

public class Actividad2x07 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerFrase(String mensaje, int longitudMinima,
            int longitudMaxima) {

        String frase;

        do {
            System.out.print(mensaje);
            frase = teclado.nextLine();

            if (frase.length() < longitudMinima
                    || frase.length() > longitudMaxima) {

                System.out.println("Error: la frase debe tener entre "
                        + longitudMinima + " y " + longitudMaxima
                        + " caracteres.");
            }

        } while (frase.length() < longitudMinima
                || frase.length() > longitudMaxima);

        return frase;
    }

    public static void main(String[] args) {

        String frase = leerFrase("Escribe una frase: ", 10, 40);

        int longitud = frase.length();

        System.out.println("\nRotaciones hacia la derecha:");

        String derecha = frase;

        for (int i = 0; i < longitud; i++) {
            char ultimo = derecha.charAt(longitud - 1);

            derecha = ultimo + derecha.substring(0, longitud - 1);

            System.out.println(derecha);
        }

        System.out.println("\nRotaciones hacia la izquierda:");

        String izquierda = frase;

        for (int i = 0; i < longitud; i++) {
            char primero = izquierda.charAt(0);

            izquierda = izquierda.substring(1) + primero;

            System.out.println(izquierda);
        }

        teclado.close();
    }
}
