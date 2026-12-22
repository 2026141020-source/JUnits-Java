package Actividad03;

import java.util.Scanner;

public class Ejercicio10 {

    public static int factorial(int n) {

        int f = 1;

        for (int i = 1; i <= n; i++) {
            f = f * i;
        }

        return f;
    }

    public static int binomio(int m, int n) {

        return factorial(m) / (factorial(n) * factorial(m - n));
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int m, n, resultado;

        System.out.print("Ingrese m: ");
        m = teclado.nextInt();

        System.out.print("Ingrese n: ");
        n = teclado.nextInt();

        resultado = binomio(m, n);

        System.out.println("Coeficiente binomial: " + resultado);
        
        teclado.close();
    }
}