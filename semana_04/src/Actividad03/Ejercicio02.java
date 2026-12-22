package Actividad03;

import java.util.Scanner;

public class Ejercicio02 {

    public static boolean vocal(char caracter) {

        return caracter == 'a' || caracter == 'e' ||
               caracter == 'i' || caracter == 'o' ||
               caracter == 'u' ||
               caracter == 'A' || caracter == 'E' ||
               caracter == 'I' || caracter == 'O' ||
               caracter == 'U';
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese un carácter: ");
        char caracter = teclado.next().charAt(0);

        boolean resultado = vocal(caracter);

        System.out.println("¿Es una vocal?: " + resultado);

        teclado.close();
    }
}