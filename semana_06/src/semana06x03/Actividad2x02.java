package semana06x03;


import java.util.Scanner;

public class Actividad2x02 {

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

    public static boolean esSignoPuntuacion(char caracter) {
        return caracter == '.'
                || caracter == ','
                || caracter == ';'
                || caracter == ':'
                || caracter == '-'
                || caracter == '\''
                || caracter == '"'
                || caracter == '('
                || caracter == ')'
                || caracter == '['
                || caracter == ']'
                || caracter == '{'
                || caracter == '}'
                || caracter == '¿'
                || caracter == '?'
                || caracter == '¡'
                || caracter == '!';
    }

    public static void main(String[] args) {

        String frase = leerFrase("Escribe una frase: ", 60);

        int contador = 0;
        String signos = "";

        for (int i = 0; i < frase.length(); i++) {
            char caracter = frase.charAt(i);

            if (esSignoPuntuacion(caracter)) {
                contador++;
                signos += caracter + " ";
            }
        }

        System.out.println("Número de signos de puntuación: " + contador);
        System.out.println("Signos de puntuación encontrados: " + signos);
    }
}
