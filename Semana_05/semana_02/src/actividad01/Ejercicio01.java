package actividad01;

import java.util.Scanner;

public class Ejercicio01 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int a, b, c;

        System.out.print("¿Número Entero A? ");
        a = entrada.nextInt();

        System.out.print("¿Número Entero B? ");
        b = entrada.nextInt();

        System.out.print("¿Número Entero C? ");
        c = entrada.nextInt();

        System.out.println(a + " " + b + " " + c);
        entrada.close();
    }
}