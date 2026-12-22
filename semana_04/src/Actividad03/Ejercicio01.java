package Actividad03;

import java.util.Scanner;

public class Ejercicio01 {

    public static boolean digito(char caracter) {

        return caracter >= '0' && caracter <= '9';
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese un carácter: ");
        char caracter = teclado.next().charAt(0);

        boolean resultado = digito(caracter);

        System.out.println("¿Es un dígito?: " + resultado);

        teclado.close();
    }
}