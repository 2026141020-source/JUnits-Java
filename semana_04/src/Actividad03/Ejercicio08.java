package Actividad03;

import java.util.Scanner;

public class Ejercicio08 {

    public static void factoresPrimos(int n) {

        int divisor = 2;

        while (n > 1) {

            while (n % divisor == 0) {
                System.out.println(divisor);
                n = n / divisor;
            }

            divisor++;
        }
    }

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int n;

        System.out.print("Ingrese un entero positivo: ");
        n = teclado.nextInt();

        factoresPrimos(n);
        
        teclado.close();
        
    }
}