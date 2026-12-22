package actividad01;
import java.util.Scanner;

public class Ejercicio02 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int a, b, c;

        System.out.print("¿Número Entero A? ");
        a = entrada.nextInt();

        System.out.print("¿Número Entero B? ");
        b = entrada.nextInt();

        System.out.print("¿Número Entero C? ");
        c = entrada.nextInt();

        System.out.println();
        System.out.println("NÚMEROS ENTEROS ALINEADOS POR LA DERECHA:");

        System.out.printf("A = %5d%n", a);
        System.out.printf("B = %5d%n", b);
        System.out.printf("C = %5d%n", c);

        System.out.println();
        System.out.println("NÚMEROS ENTEROS ALINEADOS POR LA IZQUIERDA:");

        System.out.printf("A = %-5d%n", a);
        System.out.printf("B = %-5d%n", b);
        System.out.printf("C = %-5d%n", c);
        entrada.close();
    }
}