package actividad01;

import java.util.Scanner;

public class Ejercicio04 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double A;
        double B;

       
        System.out.print("¿Número Real A? ");
        A = entrada.nextDouble();

    
        System.out.print("¿Número Real B? ");
        B = entrada.nextDouble();

       
        System.out.printf("%.1f + %.1f = %.1f%n", A, B, A + B);
        System.out.printf("%.1f - %.1f = %.1f%n", A, B, A - B);
        System.out.printf("%.1f * %.1f = %.2f%n", A, B, A * B);
        System.out.printf("%.1f / %.1f = %.6f%n", A, B, A / B);

        entrada.close();
    }
}
