package actividad02;

import java.util.Scanner;

public class Ejercicio4_6 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int x;
        int y;

        System.out.print("Ingrese el valor de x: ");
        x = teclado.nextInt();

        System.out.print("Ingrese el valor de y: ");
        y = teclado.nextInt();

        System.out.println("x / y = " + (x / y));
        System.out.println("x % y = " + (x % y));

        teclado.close();
    }
}