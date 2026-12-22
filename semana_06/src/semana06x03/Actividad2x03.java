package semana06x03;


import java.util.Scanner;

public class Actividad2x03 {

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

    public static boolean esVocal(char letra) {
        return letra == 'a' || letra == 'e' || letra == 'i'
                || letra == 'o' || letra == 'u'
                || letra == 'A' || letra == 'E' || letra == 'I'
                || letra == 'O' || letra == 'U';
    }

    public static boolean esConsonante(char letra) {
        return (letra >= 'a' && letra <= 'z'
                || letra >= 'A' && letra <= 'Z'
                || letra == 'ñ' || letra == 'Ñ')
                && !esVocal(letra);
    }

    public static void main(String[] args) {

        String frase = leerFrase("Escribe una frase: ", 60);

        int contadorVocales = 0;
        int contadorConsonantes = 0;

        String vocales = "";
        String consonantes = "";

        for (int i = 0; i < frase.length(); i++) {

            char letra = frase.charAt(i);

            if (esVocal(letra)) {
                contadorVocales++;
                vocales += letra + " ";
            } else if (esConsonante(letra)) {
                contadorConsonantes++;
                consonantes += letra + " ";
            }
        }

        System.out.println("\nNúmero de vocales: " + contadorVocales);
        System.out.println("Vocales encontradas: " + vocales);

        System.out.println("\nNúmero de consonantes: " + contadorConsonantes);
        System.out.println("Consonantes encontradas: " + consonantes);
    }
}
