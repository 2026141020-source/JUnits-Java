package Actividad03;

import java.util.Scanner;

public class Ejercicio09 {

    public static void cambiarBase(int n, int b) {

        String resultado = "";

        while (n > 0) {

            int resto = n % b;

            resultado = resto + resultado;

            n = n / b;
        }

        System.out.println("Representacion: " + resultado);
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int n, b;

        System.out.print("Ingrese el numero: ");
        n = teclado.nextInt();

        System.out.print("Ingrese la base: ");
        b = teclado.nextInt();

        cambiarBase(n, b);
        
        teclado.close();
    }
}