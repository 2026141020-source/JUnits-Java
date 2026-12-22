package semana06x03;

import java.util.Scanner;

public class Actividad2x14 {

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

    public static int contarApariciones(String letraDoble, String frase) {
        int contador = 0;

        for (int i = 0; i <= frase.length() - 2; i++) {
            String pareja = frase.substring(i, i + 2);

            if (pareja.equals(letraDoble)) {
                contador++;
            }
        }

        return contador;
    }

    public static void main(String[] args) {

        String frase = leerFraseEnMayusculas(
                "Escribe una frase en mayúsculas: ");

        boolean[] letrasDoblesContadas = new boolean[65536];
        int doblesDistintas = 0;

        System.out.println("\nApariciones de cada letra doble:");

        for (int i = 0; i < frase.length() - 1; i++) {

            char letra1 = frase.charAt(i);
            char letra2 = frase.charAt(i + 1);

            if (letra1 == letra2
                    && ((letra1 >= 'A' && letra1 <= 'Z')
                    || letra1 == 'Ñ'
                    || letra1 == 'Á' || letra1 == 'É'
                    || letra1 == 'Í' || letra1 == 'Ó'
                    || letra1 == 'Ú' || letra1 == 'Ü')) {

                if (!letrasDoblesContadas[letra1]) {

                    String letraDoble = "" + letra1 + letra2;

                    int apariciones = contarApariciones(letraDoble, frase);

                    System.out.println(letraDoble + ": " + apariciones);

                    letrasDoblesContadas[letra1] = true;
                    doblesDistintas++;
                }
            }
        }

        System.out.println("\nNúmero de letras dobles distintas: "
                + doblesDistintas);

        teclado.close();
    }
}
