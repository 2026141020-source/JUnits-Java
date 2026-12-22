package actividad05;

import java.util.Scanner;

public class actividad05x09 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double A, B, C, medio;

        System.out.print("Ingrese el primer numero: ");
        A = teclado.nextDouble();

        System.out.print("Ingrese el segundo numero: ");
        B = teclado.nextDouble();

        System.out.print("Ingrese el tercer numero: ");
        C = teclado.nextDouble();

        if ((A > B && A < C) || (A < B && A > C)) {

            medio = A;

        } else {

            if ((B > A && B < C) || (B < A && B > C)) {

                medio = B;

            } else {

                medio = C;
            }
        }

        System.out.println("El numero medio es: " + medio);

        teclado.close();
    }
}