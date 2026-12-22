package semana06x03;

import java.util.Scanner;

public class Actividad1x04 {

    public static boolean esLetra(char caracter) {
        return (caracter >= 'A' && caracter <= 'Z')
                || (caracter >= 'a' && caracter <= 'z')
                || caracter == 'Ñ'
                || caracter == 'ñ'
                || caracter == 'Á'
                || caracter == 'É'
                || caracter == 'Í'
                || caracter == 'Ó'
                || caracter == 'Ú'
                || caracter == 'á'
                || caracter == 'é'
                || caracter == 'í'
                || caracter == 'ó'
                || caracter == 'ú';
    }

    public static char convertirALetraMayuscula(char caracter) {
        if ((caracter >= 'a' && caracter <= 'z')
                || caracter == 'ñ'
                || caracter == 'á'
                || caracter == 'é'
                || caracter == 'í'
                || caracter == 'ó'
                || caracter == 'ú') {
            return Character.toUpperCase(caracter);
        }

        return caracter;
    }

    public static char convertirALetraMinuscula(char caracter) {
        if ((caracter >= 'A' && caracter <= 'Z')
                || caracter == 'Ñ'
                || caracter == 'Á'
                || caracter == 'É'
                || caracter == 'Í'
                || caracter == 'Ó'
                || caracter == 'Ú') {
            return Character.toLowerCase(caracter);
        }

        return caracter;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("¿Carácter? ");
        char caracter = teclado.next().charAt(0);

        if (!esLetra(caracter)) {
            System.out.println("Error: el carácter no es una letra.");
        } else {
            System.out.println("En mayúscula: "
                    + convertirALetraMayuscula(caracter));

            System.out.println("En minúscula: "
                    + convertirALetraMinuscula(caracter));
        }

        teclado.close();
    }
}
