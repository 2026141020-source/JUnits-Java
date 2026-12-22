package semana06x03;


import java.util.Scanner;

public class Actividad2x04 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerFrase(String mensaje, int longitudMaxima) {
        String frase;

        do {
            System.out.print(mensaje);
            frase = teclado.nextLine();

            if (frase.length() > longitudMaxima) {
                System.out.println("Error: la frase no debe superar "
                        + longitudMaxima + " caracteres.");
            }

        } while (frase.length() > longitudMaxima);

        return frase;
    }

    public static void main(String[] args) {

        String frase = leerFrase("Escribe una frase: ", 60);

        String caracteresPares = "";
        String caracteresImpares = "";

        for (int i = 0; i < frase.length(); i++) {

            if (i % 2 == 0) {
                caracteresPares += frase.charAt(i);
            } else {
                caracteresImpares += frase.charAt(i);
            }
        }

        System.out.println("Caracteres de posiciones pares: "
                + caracteresPares);

        System.out.println("Caracteres de posiciones impares: "
                + caracteresImpares);
    }
}
