package actividad02;

import java.util.Scanner;

public class Ejercicio4_8 {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double numero1;
        double numero2;
        double suma;

        System.out.print("Ingrese el primer número: ");
        numero1 = teclado.nextDouble();

        System.out.print("Ingrese el segundo número: ");
        numero2 = teclado.nextDouble();

        suma = numero1 + numero2;

        System.out.println("La suma es: " + suma);
        teclado.close();
    }
}