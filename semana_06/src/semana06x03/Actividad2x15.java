package semana06x03;

import java.util.Scanner;

public class Actividad2x15 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerFraseEnMayusculas(String mensaje) {
        String frase;
        boolean contieneMinusculas;

        do {
            System.out.print(mensaje);
            frase = teclado.nextLine();

            contieneMinusculas = false;

            for (int i = 0; i < frase.length(); i++) {
                char letra = frase.charAt(i);

                if ((letra >= 'a' && letra <= 'z')
                        || letra == 'ñ'
                        || letra == 'á' || letra == 'é'
                        || letra == 'í' || letra == 'ó'
                        || letra == 'ú' || letra == 'ü') {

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

    public static void main(String[] args) {

        String frase = leerFraseEnMayusculas(
                "Escribe una frase en mayúsculas: ");

        char[] vocales = {'A', 'E', 'I', 'O', 'U'};
        int[] apariciones = new int[5];

        for (int i = 0; i < frase.length(); i++) {
            char letra = frase.charAt(i);

            for (int j = 0; j < vocales.length; j++) {
                if (letra == vocales[j]) {
                    apariciones[j]++;
                }
            }
        }

        int maximo = 0;

        for (int i = 0; i < apariciones.length; i++) {
            if (apariciones[i] > maximo) {
                maximo = apariciones[i];
            }
        }

        if (maximo == 0) {
            System.out.println("La frase no contiene vocales mayúsculas.");
        } else {
            System.out.print("Vocal(es) mayúscula(s) más frecuente(s): ");

            for (int i = 0; i < apariciones.length; i++) {
                if (apariciones[i] == maximo) {
                    System.out.print(vocales[i] + " ");
                }
            }

            System.out.println();
            System.out.println("Número de apariciones: " + maximo);
        }

        teclado.close();
    }
}
