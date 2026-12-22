package semana06x03;


import java.util.Scanner;

public class Actividad2x06 {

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

        String fraseParcial = "";

        for (int i = 0; i < frase.length(); i++) {

            fraseParcial += frase.charAt(i);

            System.out.println(fraseParcial);
        }

        teclado.close();
    }
}
