package semana06x03;


import java.util.Scanner;

public class Actividad2x01 {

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

        int contadorMayusculas = 0;
        int contadorMinusculas = 0;

        String letrasMayusculas = "";
        String letrasMinusculas = "";

        for (int i = 0; i < frase.length(); i++) {
            char caracter = frase.charAt(i);

            if ((caracter >= 'A' && caracter <= 'Z')
                    || caracter == 'Ñ') {

                contadorMayusculas++;
                letrasMayusculas += caracter + " ";

            } else if ((caracter >= 'a' && caracter <= 'z')
                    || caracter == 'ñ') {

                contadorMinusculas++;
                letrasMinusculas += caracter + " ";
            }
        }

        System.out.println("Número de letras mayúsculas: "
                + contadorMayusculas);
        System.out.println("Letras mayúsculas: "
                + letrasMayusculas);

        System.out.println("Número de letras minúsculas: "
                + contadorMinusculas);
        System.out.println("Letras minúsculas: "
                + letrasMinusculas);
    }
}
