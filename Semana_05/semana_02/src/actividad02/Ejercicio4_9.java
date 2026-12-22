package actividad02;

import java.util.Scanner;

public class Ejercicio4_9 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int x;

        System.out.print("Ingrese un número entero: ");
        x = teclado.nextInt();

        if (x < 0) {
            System.out.println("El número pertenece a la categoría: x < 0");
        } else if (x >= 0 && x <= 100) {
            System.out.println("El número pertenece a la categoría: 0 <= x <= 100");
        } else {
            System.out.println("El número pertenece a la categoría: x > 100");
            teclado.close();
        }
    }
}