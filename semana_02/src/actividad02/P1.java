package actividad02;

import java.util.Scanner;

public class P1 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int num1, num2;

        System.out.print("Ingrese el primer entero de tres digitos: ");
        num1 = entrada.nextInt();

        System.out.print("Ingrese el segundo entero de tres digitos: ");
        num2 = entrada.nextInt();

        System.out.println("Producto: " + (num1 * num2));
        System.out.println("Cociente: " + (num1 / num2));
        System.out.println("Resto: " + (num1 % num2));

        entrada.close();
    }
}