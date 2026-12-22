package semana06x03;


import java.util.Scanner;

public class Actividad2x10 {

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

    public static int contarEspacios(String frase) {

        int contador = 0;

        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == ' ') {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {

        String frase = leerFrase("Escribe una frase: ", 10, 60);

        int numeroEspacios = contarEspacios(frase);

        int numeroPalabras = numeroEspacios + 1;

        if (frase.startsWith(" ")) {
            numeroPalabras--;
        }

        if (frase.endsWith(" ")) {
            numeroPalabras--;
        }

        System.out.println("Número de palabras: " + numeroPalabras);

        teclado.close();
    }
}
