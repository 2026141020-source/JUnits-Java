package actividad02;

import java.util.Scanner;

public class Ejercicio4_3 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int xC = 1;

        while (xC == 1) {

            System.out.print("Ingrese el numero: ");
            int n = teclado.nextInt();

            if (n > 0) {

                System.out.println("Es positivo");

            } else if (n < 0) {

                System.out.println("Es negativo");

            } else {

                System.out.println("Es cero");

            }

            System.out.print("¿Desea continuar? (1 = SI / 0 = NO): ");
            xC = teclado.nextInt();

        }

        teclado.close();

    }

}