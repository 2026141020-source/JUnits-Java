package semana06x03;


import java.util.Scanner;

public class Actividad2x13 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerFraseEnMayusculas(String mensaje) {
        String frase;
        boolean contieneMinusculas;

        do {
            System.out.print(mensaje);
            frase = teclado.nextLine();

            contieneMinusculas = false;

            for (int i = 0; i < frase.length(); i++) {
                char caracter = frase.charAt(i);

                if (caracter >= 'a' && caracter <= 'z'
                        || caracter == 'ñ' || caracter == 'á'
                        || caracter == 'é' || caracter == 'í'
                        || caracter == 'ó' || caracter == 'ú'
                        || caracter == 'ü') {

                    contieneMinusculas = true;
                    break;
                }
            }

            if (contieneMinusculas) {
                System.out.println(
                    "Error: la frase no debe contener letras minúsculas.");
            }

        } while (contieneMinusculas);

        return frase;
    }

    public static int contarApariciones(char letra, String frase) {
        int contador = 0;

        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) == letra) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {

        String frase = leerFraseEnMayusculas(
                "Escribe una frase en mayúsculas: ");

        boolean[] letrasContadas = new boolean[65536];
        int letrasDistintas = 0;

        System.out.println("\nApariciones de cada letra:");

        for (int i = 0; i < frase.length(); i++) {
            char letra = frase.charAt(i);

            if ((letra >= 'A' && letra <= 'Z')
                    || letra == 'Ñ'
                    || letra == 'Á' || letra == 'É'
                    || letra == 'Í' || letra == 'Ó'
                    || letra == 'Ú' || letra == 'Ü') {

                if (!letrasContadas[letra]) {
                    int apariciones = contarApariciones(letra, frase);

                    System.out.println(letra + ": " + apariciones);

                    letrasContadas[letra] = true;
                    letrasDistintas++;
                }
            }
        }

        System.out.println("\nNúmero de letras mayúsculas distintas: "
                + letrasDistintas);

        teclado.close();
    }
}
