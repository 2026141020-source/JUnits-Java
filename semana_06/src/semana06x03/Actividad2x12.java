package semana06x03;


import java.util.Scanner;

public class Actividad2x12 {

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

    public static String invertirFrase(String frase) {

        String[] palabras = frase.split(" ");
        String fraseInvertida = "";

        for (int i = palabras.length - 1; i >= 0; i--) {

            fraseInvertida += palabras[i];

            if (i > 0) {
                fraseInvertida += " ";
            }
        }

        return fraseInvertida;
    }

    public static void main(String[] args) {

        String frase = leerFrase("Escribe una frase: ", 10, 60);

        String resultado = invertirFrase(frase);

        System.out.println("Frase invertida: " + resultado);

        teclado.close();
    }
}
