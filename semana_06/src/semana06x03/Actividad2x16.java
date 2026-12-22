package semana06x03;


import java.util.Scanner;

public class Actividad2x16 {

    static Scanner teclado = new Scanner(System.in);

    public static String leerPalabraEnMayusculas(String mensaje) {
        String palabra;
        boolean valida;

        do {
            System.out.print(mensaje);
            palabra = teclado.nextLine();

            valida = !palabra.isEmpty();

            for (int i = 0; i < palabra.length(); i++) {
                char letra = palabra.charAt(i);

                if (!((letra >= 'A' && letra <= 'Z') || letra == 'Ñ')) {
                    valida = false;
                    break;
                }
            }

            if (!valida) {
                System.out.println(
                    "Error: escribe una palabra formada solo por letras mayúsculas, incluida la Ñ.");
            }

        } while (!valida);

        return palabra;
    }

    public static int contarApariciones(char letra, String palabra) {
        int contador = 0;

        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) == letra) {
                contador++;
            }
        }

        return contador;
    }

    public static boolean sonAnagramas(String palabra1, String palabra2) {

        if (palabra1.length() != palabra2.length()) {
            return false;
        }

        for (int i = 0; i < palabra1.length(); i++) {
            char letra = palabra1.charAt(i);

            int apariciones1 = contarApariciones(letra, palabra1);
            int apariciones2 = contarApariciones(letra, palabra2);

            if (apariciones1 != apariciones2) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        String palabra1 = leerPalabraEnMayusculas(
                "Escribe la primera palabra en mayúsculas: ");

        String palabra2 = leerPalabraEnMayusculas(
                "Escribe la segunda palabra en mayúsculas: ");

        if (sonAnagramas(palabra1, palabra2)) {
            System.out.println("Las dos palabras son anagramas.");
        } else {
            System.out.println("Las dos palabras no son anagramas.");
        }

        teclado.close();
    }
}
